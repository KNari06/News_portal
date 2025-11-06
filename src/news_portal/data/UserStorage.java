package news_portal.data;

import news_portal.core.UserSubscriber;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserStorage {
    private final List<UserSubscriber> polzovateli = new ArrayList<>();

    public void addUser(UserSubscriber u) { polzovateli.add(u); }

    public Optional<UserSubscriber> findByName(String name) {
        return polzovateli.stream().filter(u -> u.poluchitProfil().getName().equalsIgnoreCase(name)).findFirst();
    }

    public List<UserSubscriber> getAll() { return new ArrayList<>(polzovateli); }
}
