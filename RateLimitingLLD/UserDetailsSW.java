package RateLimitingLLD;

public class UserDetailsSW extends UserDetails {

    protected long prevCount;
    protected long prevTimestamp;

    public UserDetailsSW() {
        super();
        prevTimestamp = timestamp;
        prevCount = 0;
    }

    public void rotateWindow(long now) {
        prevCount = count;
        prevTimestamp = timestamp;
        timestamp = now;
        count = 0;
    }
}
