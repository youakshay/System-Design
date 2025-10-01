import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
    public static void main(String[] args) {
        UserToBucket userToBucket = UserToBucket.getInstance();

        ExecutorService service = Executors.newFixedThreadPool(10);
        for(int i=0;i<10;i++) {
            service.execute(() -> userToBucket.accessApplication(1));
        }

        service.shutdown();
    }
}
