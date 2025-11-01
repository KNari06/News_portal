package news_portal.core;

import news_portal.models.News;

public interface Subscriber {
    void update(News news);
}
