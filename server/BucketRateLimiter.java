package server;


import java.util.concurrent.ConcurrentHashMap;

import server.Models.UserBucket;

public class BucketRateLimiter implements Ratelimiter {
    private int capacity ; 
    private ConcurrentHashMap<String , UserBucket> db ; 
    private int refillRate ; 

    public BucketRateLimiter() {
        this.capacity = 100 ; 
        this.db = new ConcurrentHashMap<>() ; 
        this.refillRate = 5 ; 
    }

    @Override
    public boolean requestValidation(String clientId, String ipAddress) {

        UserBucket user = db.computeIfAbsent(clientId, UserBucket::new) ; 
        return user.allowRequest() ; 
        

    }

    @Override
    public void setCapacity(int capacity) {
        this.capacity = capacity ; 
    }
    public void setRefillRate(int rate) {
        this.refillRate = rate ; 
    }
    
}
