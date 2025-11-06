package news_portal.data;

import news_portal.factory.NewsFactory;

public class DataInitializer {
    public static void initialise(NewsStorage storage, NewsFactory factory) {
        storage.add(factory.create("SPORT", "Mbappé scores a hat-trick", "Mbappé led PSG to a 3-1 win with a brilliant hat-trick."));
        storage.add(factory.create("SPORT", "Volleyball: Kazakhstan wins", "Kazakhstan beats Uzbekistan 3-0 in qualifiers."));
        storage.add(factory.create("SPORT", "Hamilton wins Monaco", "Lewis Hamilton dominated the rainy Monaco GP."));
        storage.add(factory.create("SPORT", "Bayern clinches title", "Bayern Munich secures another Bundesliga crown."));
        storage.add(factory.create("SPORT", "Novak wins again", "Djokovic claimed another Grand Slam title."));
        storage.add(factory.create("SPORT", "Almaty Lions triumphant", "Almaty Lions win national basketball final."));
        storage.add(factory.create("SPORT", "New swimming world record", "A young swimmer broke the 100m freestyle record."));
        storage.add(factory.create("SPORT", "Local derby ends 2-2", "Intense match with last-minute equaliser."));
        storage.add(factory.create("SPORT", "Boxing: GGG returns", "Golovkin made a successful comeback with a KO."));
        storage.add(factory.create("SPORT", "Youth football rising stars", "Several academy players impress scouts."));

        storage.add(factory.create("POLITICS", "US elections announced", "A major campaign announcement shocks the political world."));
        storage.add(factory.create("POLITICS", "UN climate resolution", "Global leaders approve a new climate agreement."));
        storage.add(factory.create("POLITICS", "Peace talks progress", "Negotiators report tentative progress on ceasefire."));
        storage.add(factory.create("POLITICS", "New prime minister elected", "Parliament confirmed a new PM after coalition talks."));
        storage.add(factory.create("POLITICS", "Trade deals signed", "Two countries sign a major bilateral trade agreement."));
        storage.add(factory.create("POLITICS", "Local reforms introduced", "Government proposes changes to electoral law."));
        storage.add(factory.create("POLITICS", "Sanctions extended", "New sanctions target key economic sectors."));
        storage.add(factory.create("POLITICS", "Summit discusses security", "Regional summit focuses on security cooperation."));
        storage.add(factory.create("POLITICS", "Protests in capital", "Large-scale demonstrations call for reforms."));
        storage.add(factory.create("POLITICS", "Diplomatic visits", "High-level delegations visit neighboring states."));

        storage.add(factory.create("MAIN", "Tech startup raises funds", "A promising startup secured a major investment round."));
        storage.add(factory.create("MAIN", "New smartphone released", "Leading brand unveils its latest flagship phone."));
        storage.add(factory.create("MAIN", "Metro line expansion", "City begins construction of a new metro connection."));
        storage.add(factory.create("MAIN", "Healthcare innovation", "Hospitals adopt AI-assisted diagnostic tools."));
        storage.add(factory.create("MAIN", "Education reform launched", "Digital learning initiative rolls out in schools."));
        storage.add(factory.create("MAIN", "Economic indicators improve", "Latest reports show steady GDP growth."));
        storage.add(factory.create("MAIN", "Cultural festival opens", "Annual festival features films and performances."));
        storage.add(factory.create("MAIN", "Green energy investments", "Major projects announced in renewable energy sector."));
        storage.add(factory.create("MAIN", "Local market thrives", "Small businesses report stronger sales this quarter."));
        storage.add(factory.create("MAIN", "Art exhibition draws crowds", "Museum hosts acclaimed international exhibition."));
    }
}
