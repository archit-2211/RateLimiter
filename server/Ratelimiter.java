package server;


public interface Ratelimiter {

    public boolean requestValidation(String clientId, String ipAddress); 
    public void setCapacity(int capacity) ; 
    
}