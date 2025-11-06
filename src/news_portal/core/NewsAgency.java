package news_portal.core;

import news_portal.models.News;

import java.util.ArrayList;
import java.util.List;

public class NewsAgency {
    private final List<Subscriber> podpischiki = new ArrayList<>();

    public void register(Subscriber s) {
        if (!podpischiki.contains(s)) podpischiki.add(s);
    }

    public void unregister(Subscriber s) {
        podpischiki.remove(s);
    }

    public void publish(News novost) {
        for (Subscriber s : new ArrayList<>(podpischiki)) {
            s.update(novost);
        }
    }

    public int countSubscribers() {
        return podpischiki.size();
    }
}
