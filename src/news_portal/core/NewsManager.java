package news_portal.core;

import news_portal.data.NewsStorage;
import news_portal.factory.NewsFactory;
import news_portal.models.News;

import java.util.List;

public class NewsManager {
    private final NewsStorage hranilishche;
    private final NewsAgency agentstvo;
    private final NewsFactory fabrika;

    public NewsManager(NewsStorage hranilishche, NewsAgency agentstvo, NewsFactory fabrika) {
        this.hranilishche = hranilishche;
        this.agentstvo = agentstvo;
        this.fabrika = fabrika;
    }

    public void publishNews(String tip, String zagolovok, String tekst) {
        News n = fabrika.create(tip, zagolovok, tekst);
        hranilishche.add(n);
        agentstvo.publish(n);
    }

    public List<News> getAll() { return hranilishche.getAll(); }

    public News findById(int id) { return hranilishche.find(id); }

    public List<News> getByCategory(String cat) { return hranilishche.getByCategory(cat); }
}
