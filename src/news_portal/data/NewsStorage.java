package news_portal.data;

import news_portal.models.News;
import news_portal.models.MainNews;
import news_portal.models.SportNews;
import news_portal.models.PoliticsNews;
import java.util.ArrayList;
import java.util.List;

public class NewsStorage {
    private List<News> all = new ArrayList<>();
    private int nextId = 1;

    public void initDefaultNews() {
        // === SPORT NEWS ===
        add(new SportNews("Mbappe scores a hat-trick!", "PSG defeated Barcelona 3:1 as Kylian Mbappe scored three stunning goals in the Champions League."));
        add(new SportNews("Kazakhstan volleyball team wins!", "The Kazakhstan national volleyball team beat Uzbekistan 3:0 in the Asian qualification tournament."));
        add(new SportNews("Messi joins Inter Miami", "Lionel Messi officially signed with Inter Miami and made his debut in the MLS."));
        add(new SportNews("Real Madrid beats Manchester City", "Real Madrid advanced to the Champions League final after a 2:0 victory at Bernabeu."));
        add(new SportNews("Novak Djokovic wins Australian Open", "Djokovic claims his 11th Australian Open title after a tough five-set match."));
        add(new SportNews("Hamilton dominates in Monaco", "Lewis Hamilton wins Monaco Grand Prix with an incredible performance under rain."));
        add(new SportNews("Bayern Munich wins Bundesliga again", "Bayern Munich secures their 12th consecutive Bundesliga title."));
        add(new SportNews("Kazakhstan wins bronze in biathlon", "Kazakh team takes third place in the men's relay at the Biathlon World Cup."));
        add(new SportNews("Almaty Lions crowned champions", "Basketball club Almaty Lions win the National League for the first time."));
        add(new SportNews("New world record in swimming", "A 17-year-old swimmer broke the world record in 100m freestyle."));

        // === POLITICS NEWS ===
        add(new PoliticsNews("US Elections 2028: Trump returns", "Donald Trump officially announced his campaign for the 2028 US presidential election."));
        add(new PoliticsNews("UN approves new climate resolution", "The UN passed a global climate resolution with stricter CO₂ regulations."));
        add(new PoliticsNews("Russia and Ukraine reach agreement", "Moscow and Kyiv signed a temporary humanitarian ceasefire deal."));
        add(new PoliticsNews("UK elects new Prime Minister", "The United Kingdom voted in a new Prime Minister after a heated election."));
        add(new PoliticsNews("CIS Summit in Bishkek", "Leaders of CIS countries gathered in Bishkek to discuss regional security."));
        add(new PoliticsNews("China and India strengthen ties", "Beijing and New Delhi signed new economic and trade cooperation agreements."));
        add(new PoliticsNews("France protests continue", "Massive demonstrations continue in Paris against the pension reform."));
        add(new PoliticsNews("Iran faces new sanctions", "The EU expanded sanctions on Iran’s energy companies and trade organizations."));
        add(new PoliticsNews("Kazakhstan constitutional reform", "Kazakhstan debates changes in its electoral and constitutional laws."));
        add(new PoliticsNews("Global leaders meet for peace talks", "International summit focused on promoting peace in Eastern Europe."));

        // === MAIN NEWS ===
        add(new MainNews("Global economy shows steady growth", "World GDP grows by 3.2% as technology and renewable energy sectors expand."));
        add(new MainNews("New AI technology revolutionizes healthcare", "AI-driven diagnostics reduce hospital errors and improve patient outcomes."));
        add(new MainNews("Apple releases iPhone 16", "Apple's latest iPhone comes with an advanced AI camera and longer battery life."));
        add(new MainNews("Tesla launches Cybertruck 2.0", "Tesla unveils its redesigned electric pickup with enhanced range and durability."));
        add(new MainNews("Kazakhstan’s economy grows by 3.5%", "Government reports steady GDP growth supported by the oil and tech sectors."));
        add(new MainNews("Oil prices reach $95 per barrel", "Global oil prices hit a two-year high amid OPEC production cuts."));
        add(new MainNews("Education reform announced", "Kazakhstan launches a digital education initiative across all schools."));
        add(new MainNews("New metro line in Astana", "Construction begins on the new Astana Metro line connecting downtown with the airport."));
        add(new MainNews("National currency stabilizes", "Kazakhstan’s tenge remains stable following National Bank interventions."));
        add(new MainNews("Eco-friendly startups on the rise", "Young entrepreneurs focus on green tech and sustainable solutions."));
    }

    public void add(News n) {
        n.setId(nextId++);
        all.add(n);
    }

    public List<News> getAll() {
        return all;
    }

    public News find(int id) {
        return all.stream().filter(n -> n.getId() == id).findFirst().orElse(null);
    }
}
