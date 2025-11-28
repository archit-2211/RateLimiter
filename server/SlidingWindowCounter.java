package server;

import java.util.Map;

import server.Models.UserSW;

public class SlidingWindowCounter implements Ratelimiter{

    private Map<String, UserSW> db ; 
    private int capacity = 10 ; 
    private long windowDuration ; 

    public SlidingWindowCounter(int capacity , long windowDuration ) {
        this.capacity = capacity ; 
        this.windowDuration = windowDuration ; 
    }


    @Override
    public boolean requestValidation(String clientId, String ipAddress) {

        return false ; 
    }

    @Override
    public void setCapacity(int capacity) {
        this.capacity = capacity ; 
    }
    
}
