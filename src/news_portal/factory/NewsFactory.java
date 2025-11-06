package news_portal.factory;

import news_portal.models.MainNews;
import news_portal.models.News;
import news_portal.models.PoliticsNews;
import news_portal.models.SportNews;

public class NewsFactory {
    public News create(String type, String title, String text) {
        switch (type.toUpperCase()) {
            case "SPORT": return new SportNews(title, text);
            case "POLITICS": return new PoliticsNews(title, text);
            default: return new MainNews(title, text);
        }
    }
}
