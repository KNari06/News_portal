package news_portal.data;

import news_portal.models.News;

import java.util.ArrayList;
import java.util.List;

public class NewsStorage {
    private final List<News> vse = new ArrayList<>();
    private int nextId = 1;

    public void add(News n) {
        n.setId(nextId++);
        vse.add(n);
    }

    public List<News> getAll() { return new ArrayList<>(vse); }

    public News find(int id) {
        return vse.stream().filter(n -> n.getId() == id).findFirst().orElse(null);
    }

    public List<News> getByCategory(String category) {
        List<News> res = new ArrayList<>();
        for (News n : vse) if (n.getCategory().name().equalsIgnoreCase(category)) res.add(n);
        return res;
    }
}
