package server.Models;

import java.util.concurrent.atomic.AtomicInteger;

public class User { 
    private String clientId ; 
    public volatile long prevTimeStamp ; 
    public volatile AtomicInteger count ; 
    
    public User(String clientId) {
        this.clientId = clientId ; 

        this.prevTimeStamp = System.currentTimeMillis() ; 
        this.count = new AtomicInteger(1) ; 
    }

    public long getPrevTimeStamp() {
        return this.prevTimeStamp ; 
    }
    
    public int getCount() {
        return this.count.get() ;  
    }
    public void resetCount(long currTime) {
        this.count.set(1) ;  

    }
    public void incrementCount() {
        this.count.incrementAndGet() ; 
    }

    
}