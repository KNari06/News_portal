package news_portal;

import news_portal.core.NewsAgency;
import news_portal.core.NewsManager;
import news_portal.core.UserManager;
import news_portal.data.DataInitializer;
import news_portal.data.NewsStorage;
import news_portal.data.UserStorage;
import news_portal.factory.NewsFactory;
import news_portal.ui.CommandObrabotka;

public class Main {
    public static void main(String[] args) {
        NewsStorage hranilishcheNovostey = new NewsStorage();
        UserStorage hranilishchePolzovateley = new UserStorage();
        NewsAgency agentstvo = new NewsAgency();
        NewsFactory fabrika = new NewsFactory();
        DataInitializer.initialise(hranilishcheNovostey, fabrika);
        NewsManager menedzherNovostey = new NewsManager(hranilishcheNovostey, agentstvo, fabrika);
        UserManager menedzherPolzovateley = new UserManager(hranilishchePolzovateley, agentstvo);
        CommandObrabotka obrabotka = new CommandObrabotka(menedzherNovostey, menedzherPolzovateley);
        obrabotka.zapustit();
    }
}
