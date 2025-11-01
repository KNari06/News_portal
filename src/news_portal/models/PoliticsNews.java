package news_portal.models;

import news_portal.core.NewsCategory;

public class PoliticsNews extends News {
    public PoliticsNews(String title, String text) {
        super(title, text, NewsCategory.POLITICS);
    }
}
