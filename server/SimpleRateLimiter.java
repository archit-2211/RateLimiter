package server;

import java.util.concurrent.ConcurrentHashMap;
import server.Models.User;

public class SimpleRateLimiter implements Ratelimiter {

    private static final long WINDOW_DURATION_MILLIS = 60_000; // 60 seconds
    private volatile int capacity; // safe, lightweight visibility
    private final ConcurrentHashMap<String, User> clientRecords;

    public SimpleRateLimiter() {
        this.capacity = 100; // default
        this.clientRecords = new ConcurrentHashMap<>();
    }

    @Override
    public boolean requestValidation(String clientId, String ipAddress) {
        User user = clientRecords.computeIfAbsent(clientId, User::new);
        
        
        long currentTime = System.currentTimeMillis();
        long elapsed = currentTime - user.getPrevTimeStamp();

        if (elapsed < WINDOW_DURATION_MILLIS) {
            if (user.getCount() >= capacity) {
                return false; // Throttled
            }
            user.incrementCount();
        } else {
            user.resetCount(currentTime); // new window
        }
        

        return true;
    }

    @Override
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
