package news_portal.models;

import news_portal.core.NewsCategory;

public class SportNews extends News {
    public SportNews(String title, String text) {
        super(title, text, NewsCategory.SPORT);
    }
}
