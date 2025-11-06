package news_portal.core;

import news_portal.data.UserStorage;
import news_portal.models.UserProfile;
import news_portal.strategies.NotificationStrategy;
import news_portal.strategies.StrategyFactory;

import java.util.Optional;

public class UserManager {
    private final UserStorage hranilishchePolzovateley;
    private final NewsAgency agentstvo;

    public UserManager(UserStorage hranilishchePolzovateley, NewsAgency agentstvo) {
        this.hranilishchePolzovateley = hranilishchePolzovateley;
        this.agentstvo = agentstvo;
    }

    public UserSubscriber register(String imya, String email, int vozrast, String strategiyaKod) {
        NotificationStrategy strategiya = StrategyFactory.create(strategiyaKod);
        UserProfile profil = new UserProfile(imya, email, vozrast);
        UserSubscriber podpischik = new UserSubscriber(profil, strategiya);
        hranilishchePolzovateley.addUser(podpischik);
        return podpischik;
    }

    public Optional<UserSubscriber> findByName(String imya) {
        return hranilishchePolzovateley.findByName(imya);
    }

    public void subscribe(UserSubscriber user) {
        user.poluchitProfil().setSubscribed(true);
        agentstvo.register(user);
    }

    public void unsubscribe(UserSubscriber user) {
        user.poluchitProfil().setSubscribed(false);
        agentstvo.unregister(user);
    }
}
