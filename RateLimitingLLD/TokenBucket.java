package RateLimitingLLD;

import java.util.concurrent.ConcurrentHashMap;

public class TokenBucket extends RateLimiter {

    private final int bucketCapacity;
    private final ConcurrentHashMap<String, UserDetailsBucket> bucketDb = new ConcurrentHashMap<>();

    public TokenBucket(int tokenGenerationRatePerSecond, int capacity) {
        super(tokenGenerationRatePerSecond, capacity);
        this.bucketCapacity = capacity;
    }

    @Override
    public boolean allowRequest(String clientId) {

        bucketDb.putIfAbsent(clientId, new UserDetailsBucket(bucketCapacity));
        UserDetailsBucket bucket = bucketDb.get(clientId);

        long now = System.currentTimeMillis();
        long elapsedSeconds = (now - bucket.getLastRefillTime()) / 1000;

        if (elapsedSeconds > 0) {
            double refillAmount = elapsedSeconds * refreshRateInSeconds;
            double newTokenCount = Math.min(bucketCapacity, bucket.getTokens() + refillAmount);

            bucket.setTokens(newTokenCount);
            bucket.setLastRefillTime(now);
        }

        if (bucket.getTokens() >= 1.0) {
            bucket.setTokens(bucket.getTokens() - 1);
            System.out.println("Request allowed (TokenBucket): " + clientId);
            return true;
        }

        System.out.println("Too many requests — TokenBucket limit reached for: " + clientId);
        return false;
    }
}
