import java.util.HashMap;
import java.util.Map;

public class UserToBucket {
    private static UserToBucket instance;
    private final Map<Integer, TokenBucket> userToBucket;

    private UserToBucket() {
        userToBucket = new HashMap<>();
    }

    public static UserToBucket getInstance() {
        if(instance == null){
            synchronized (UserToBucket.class){
                if(instance == null){
                    instance = new UserToBucket();
                }
            }
        }
        return instance;
    }

    public void accessApplication(int userId) {
        if(!userToBucket.containsKey(userId)) {
            userToBucket.put(userId, new TokenBucket(5, 1));
        }
        if(userToBucket.get(userId).allowRequest()){
            System.out.println("Permission granted!!!!");
        }else{
            System.out.println("Too many requests, please try later!!!!");
        }
    }
}
