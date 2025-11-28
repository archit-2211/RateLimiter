package RateLimitingLLD;

import java.util.concurrent.ConcurrentHashMap;

public abstract class RateLimiter {

    protected final int refreshRateInSeconds;
    protected final int thresholdRequests;

    // Key -> User details
    protected ConcurrentHashMap<String, UserDetails> db = new ConcurrentHashMap<>();

    public RateLimiter(int refreshRateInSeconds, int thresholdRequests) {
        this.refreshRateInSeconds = refreshRateInSeconds;
        this.thresholdRequests = thresholdRequests;
    }

    public abstract boolean allowRequest(String clientId);
}
