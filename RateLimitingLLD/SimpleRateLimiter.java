package RateLimitingLLD;

public class SimpleRateLimiter extends RateLimiter {

    public SimpleRateLimiter(int refreshRate, int threshold) {
        super(refreshRate, threshold);
    }

    @Override
    public boolean allowRequest(String clientId) {
        db.putIfAbsent(clientId, new UserDetails());
        UserDetails user = db.get(clientId);

        long now = System.currentTimeMillis();
        long diff = (now - user.getTimestamp()) / 1000;

        if (diff >= refreshRateInSeconds) {
            user.reset(now);
        }

        if (user.getCount() < thresholdRequests) {
            user.increment();
            System.out.println("Request allowed (Simple): " + clientId);
            return true;
        }

        System.out.println("Rate limit exceeded (Simple): " + clientId);
        return false;
    }
}
