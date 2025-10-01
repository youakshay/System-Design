import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class SlidingWindow {
    private final int noOfAllowedRequests;
    private final int timeWindow;
    Queue<Long> slidingWindow = new ConcurrentLinkedQueue<>();

    public SlidingWindow(int nowOfALlowedRequests, int timeWindow) {
        this.noOfAllowedRequests = nowOfALlowedRequests;
        this.timeWindow = timeWindow;
    }

    public boolean allowRequest() {
        long currentTime = System.currentTimeMillis();
        adjustQueue(currentTime);
        if(slidingWindow.size() < noOfAllowedRequests){
            slidingWindow.offer(currentTime);
            return true;
        }
        return false;
    }

    private void adjustQueue(long currentTime) {
        if(slidingWindow.isEmpty()) return;
        long firstCallTime = slidingWindow.peek();
        while(currentTime-firstCallTime+1 >= timeWindow) {
            slidingWindow.poll();
            if(slidingWindow.isEmpty()) return;
            firstCallTime = slidingWindow.peek();
        }
    }
}
