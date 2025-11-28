package RateLimitingLLD;

public class SlidingWindowCounter extends RateLimiter {

    public SlidingWindowCounter(int refreshRate, int threshold) {
        super(refreshRate, threshold);
    }

    @Override
    public boolean allowRequest(String clientId) {

        db.putIfAbsent(clientId, new UserDetailsSW());
        UserDetailsSW user = (UserDetailsSW) db.get(clientId);

        long now = System.currentTimeMillis();
        long diff = (now - user.timestamp) / 1000;

        if (diff >= refreshRateInSeconds) {
            user.rotateWindow(now);
        }

        double fraction = Math.min(1.0, (double) diff / refreshRateInSeconds);

        double effectiveCount = user.count + user.prevCount * (1 - fraction);

        if (effectiveCount < thresholdRequests) {
            user.increment();
            System.out.println("Request allowed (Sliding): " + clientId);
            return true;
        }

        System.out.println("Rate limit exceeded (Sliding): " + clientId);
        return false;
    }
}
