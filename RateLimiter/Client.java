import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
    public static void main(String[] args) {
        UserToRequest userToRequest = new UserToRequest();

        ExecutorService service = Executors.newFixedThreadPool(10);
        for(int i=0;i<12;i++) {
            service.execute(() -> userToRequest.accessApplication(1));
        }

        service.shutdown();
    }
}
