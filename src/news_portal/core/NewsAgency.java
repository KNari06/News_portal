package news_portal.core;

import news_portal.models.News;
import java.util.ArrayList;
import java.util.List;

public class NewsAgency {
    private List<UserSubscriber> users = new ArrayList<>();

    public void add(UserSubscriber u) {
        users.add(u);
    }

    public void remove(UserSubscriber u) {
        users.remove(u);
    }

    public void notifyAllUsers(News news) {
        for (UserSubscriber u : users) {
            u.update(news);
        }
    }
}
