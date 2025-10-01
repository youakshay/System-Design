import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;

public class UserToRequest {
    private final Map<Integer, SlidingWindow> userToRequestWindow;

    public UserToRequest() {
        userToRequestWindow = new HashMap<>();
    }

    public void accessApplication(int userId) {
        if(!userToRequestWindow.containsKey(userId)) {
            SlidingWindow window = new SlidingWindow(5, 10);
            userToRequestWindow.put(userId, window);
        }
        if(userToRequestWindow.get(userId).allowRequest()){
            System.out.println("User was able to access");
        }else{
            System.out.println("Too many requests, please try later!!!!!");
        }
    }
}
