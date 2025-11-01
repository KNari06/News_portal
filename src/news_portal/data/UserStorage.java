package news_portal.data;

import news_portal.core.UserSubscriber;
import java.util.ArrayList;
import java.util.List;

public class UserStorage {
    private List<UserSubscriber> users = new ArrayList<>();

    public void addUser(UserSubscriber u) { users.add(u); }

    public UserSubscriber findUser(String name) {
        return users.stream().filter(u -> u.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public void showAll() {
        users.forEach(u ->
                System.out.println(u.getName() + " | " + u.getEmail() + " | " + u.getStrategy().getClass().getSimpleName() + " | subscribed:" + u.isSubscribed())
        );
    }
}
