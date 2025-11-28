package RateLimitingLLD;

public class UserDetailsBucket {
    private double tokens;
    private long lastRefillTime;

    public UserDetailsBucket(double capacity) {
        this.tokens = capacity;
        this.lastRefillTime = System.currentTimeMillis();
    }

    public double getTokens() { return tokens; }
    public void setTokens(double tokens) { this.tokens = tokens; }

    public long getLastRefillTime() { return lastRefillTime; }
    public void setLastRefillTime(long lastRefillTime) { this.lastRefillTime = lastRefillTime; }
}
