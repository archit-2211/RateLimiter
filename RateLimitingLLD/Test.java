package RateLimitingLLD;

public class Test {
    public static void main(String[] args) throws InterruptedException {

        RateLimiter limiter1 = new SimpleRateLimiter(5, 3);
        RateLimiter limiter2 = new SlidingWindowCounter(5, 3);
        RateLimiter limiter3 = new TokenBucket(1, 5);

        for (int i = 0; i < 10; i++) {
            limiter1.allowRequest("Archit");
            limiter2.allowRequest("Archit");
            limiter3.allowRequest("Archit");

            Thread.sleep(800);
        }
    }
}
