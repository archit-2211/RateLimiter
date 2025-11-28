package server.Models;



public class UserBucket {

    private final String clientId;
    private final double capacity;
    private double tokens;
    private final double refillRatePerMillis; 
    private long lastRefillTimestamp;

    public UserBucket(String clientId) {
        this.clientId = clientId;
        this.capacity = 10;          // default burst capacity
        this.tokens = capacity;      // start full
        this.refillRatePerMillis = 0.005; // 5 tokens/sec
        this.lastRefillTimestamp = System.currentTimeMillis();
    }

    // Optional constructor for more dynamic rate control
    public UserBucket(String clientId, double capacity, double refillRatePerSecond) {
        this.clientId = clientId;
        this.capacity = capacity;
        this.tokens = capacity;
        this.refillRatePerMillis = refillRatePerSecond / 1000.0;
        this.lastRefillTimestamp = System.currentTimeMillis();
    }

    // Thread-safe method to check and consume a token
    public synchronized boolean allowRequest() {
        refill();

        if (tokens >= 1) {
            tokens -= 1;
            return true;
        }
        return false;
    }

    // Lazy refill logic (computed only when requests arrive)
    private void refill() {
        long now = System.currentTimeMillis();
        long elapsed = now - lastRefillTimestamp;

        if (elapsed > 0) {
            double refillAmount = elapsed * refillRatePerMillis;
            tokens = Math.min(capacity, tokens + refillAmount);
            lastRefillTimestamp = now;
        }
    }

    // For monitoring/debugging
  

    
}
