package RateLimitingLLD;

public class UserDetails {
    protected long timestamp;
    protected long count;

    public UserDetails() {
        timestamp = System.currentTimeMillis();
        count = 0;
    }

    public long getCount() { return count; }
    public long getTimestamp() { return timestamp; }

    public void increment() { count++; }

    public void reset(long newTs) {
        count = 0;
        timestamp = newTs;
    }
}
