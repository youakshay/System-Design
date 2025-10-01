public class TokenBucket {
    private int bucketCapacity;
    private int refillPerSecond;
    private long lastUpadateTime;
    private int tokens;

    public TokenBucket(int bucketCapacity, int refillPerSecond) {
        this.bucketCapacity = bucketCapacity;
        this.refillPerSecond = refillPerSecond;
        this.lastUpadateTime = System.currentTimeMillis();
        tokens = bucketCapacity;
    }

    public boolean allowRequest() {
        refreshBucket();
        if(tokens > 0){
            tokens--;
            return true;
        }

        return false;
    }

    public void refreshBucket() {
        long currentTime = System.currentTimeMillis();
        int tokensToAdd = (int)(currentTime - lastUpadateTime)/1000 * refillPerSecond;
        tokens = Math.min(tokens + tokensToAdd, bucketCapacity);
        lastUpadateTime = currentTime;
    }
}
