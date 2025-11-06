package news_portal.core;

import news_portal.models.News;
import news_portal.models.UserProfile;
import news_portal.strategies.NotificationStrategy;

import java.util.ArrayList;
import java.util.List;

public class UserSubscriber implements Subscriber {
    private UserProfile profil;
    private NotificationStrategy strategiya;
    private List<String> logUvedomleniy = new ArrayList<>();

    public UserSubscriber(UserProfile profil, NotificationStrategy strategiya) {
        this.profil = profil;
        this.strategiya = strategiya;
    }

    public UserProfile poluchitProfil() {
        return profil;
    }

    public void setStrategiya(NotificationStrategy strategiya) {
        this.strategiya = strategiya;
    }

    public NotificationStrategy getStrategiya() {
        return strategiya;
    }

    @Override
    public void update(News news) {
        if (!profil.isSubscribed()) return;
        String soobshenie = "New: " + news.getTitle() + " [" + news.getCategory() + "]";
        strategiya.send(profil.getName(), soobshenie);
        logUvedomleniy.add(soobshenie);
        if (logUvedomleniy.size() > 50) logUvedomleniy.remove(0);
    }

    public List<String> getLogUvedomleniy() {
        return new ArrayList<>(logUvedomleniy);
    }
}
