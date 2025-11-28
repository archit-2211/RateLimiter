package server.Models;

public class UserSW {
    private String clientId ; 
    private long prevTimeStamp ; 
    private int prevCount; 
    private int currCount ; 

    public UserSW (String clientId) {
        this.clientId = clientId ; 
        this.prevTimeStamp = System.currentTimeMillis() ; 

        this.prevCount = 0 ; 
        this.currCount = 1; 
    }

    private void incrementCount() {
        this.currCount +=1 ; 
    }

    private void swapWindow () {
        this.prevTimeStamp = System.currentTimeMillis() ; 
        this.prevCount = this.currCount ; 

        this.currCount = 1 ; 
    }
    
}
