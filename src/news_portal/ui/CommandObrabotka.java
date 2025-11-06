package news_portal.ui;

import news_portal.core.NewsManager;
import news_portal.core.UserManager;
import news_portal.core.UserSubscriber;
import news_portal.models.News;
import news_portal.models.UserProfile;
import news_portal.strategies.NotificationStrategy;
import news_portal.strategies.StrategyFactory;
import news_portal.strategies.decorators.LoggingDecorator;
import news_portal.strategies.decorators.TranslationDecorator;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CommandObrabotka {
    private final NewsManager menedzherNovostey;
    private final UserManager menedzherPolzovateley;
    private final Scanner skaner = new Scanner(System.in);
    private static final String ADMIN_KEY = "admin123";

    public CommandObrabotka(NewsManager nm, UserManager um) {
        this.menedzherNovostey = nm;
        this.menedzherPolzovateley = um;
    }

    public void zapustit() {
        while (true) {
            glavnoeMenu();
            String choice = skaner.nextLine().trim();
            switch (choice) {
                case "1": registraciya(); break;
                case "2": login(); break;
                case "3": prosmotrNovosteyGost(); break;
                case "4": adminDobavitNovost(); break;
                case "0": System.out.println("Exit"); return;
                default: System.out.println("Unknown"); break;
            }
        }
    }

    private void glavnoeMenu() {
        System.out.println("\n=== NEWS PORTAL ===");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Browse news (guest)");
        System.out.println("4. Add news (admin)");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }

    private void registraciya() {
        System.out.print("Enter name: ");
        String imya = skaner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = skaner.nextLine().trim();
        System.out.print("Enter age: ");
        int vozrast = Integer.parseInt(skaner.nextLine().trim());
        System.out.println("Choose notification: 1) Email 2) SMS 3) Push");
        String kod = skaner.nextLine().trim();
        UserSubscriber u = menedzherPolzovateley.register(imya, email, vozrast, kod);
        System.out.println("Registered: " + imya);
    }

    private void login() {
        System.out.print("Enter name: ");
        String imya = skaner.nextLine().trim();
        Optional<UserSubscriber> opt = menedzherPolzovateley.findByName(imya);
        if (opt.isEmpty()) { System.out.println("Not found"); return; }
        UserSubscriber user = opt.get();
        polzovatelMenu(user);
    }

    private void polzovatelMenu(UserSubscriber u) {
        while (true) {
            System.out.println("\nUser: " + u.poluchitProfil().getName());
            System.out.println("1. View profile");
            System.out.println("2. Change notification method");
            System.out.println("3. Subscribe / Unsubscribe");
            System.out.println("4. View feed");
            System.out.println("5. Read by id");
            System.out.println("6. Bookmark by id");
            System.out.println("7. View bookmarks");
            System.out.println("8. View history");
            System.out.println("9. View notifications log");
            System.out.println("0. Logout");
            System.out.print("Choice: ");
            String ch = skaner.nextLine().trim();
            switch (ch) {
                case "1": viewProfile(u); break;
                case "2": changeStrategy(u); break;
                case "3": toggleSubscription(u); break;
                case "4": viewFeedForUser(u); break;
                case "5": readById(u); break;
                case "6": bookmarkById(u); break;
                case "7": viewBookmarks(u); break;
                case "8": viewHistory(u); break;
                case "9": viewNotifications(u); break;
                case "0": return;
                default: System.out.println("Unknown"); break;
            }
        }
    }

    private void viewProfile(UserSubscriber u) {
        UserProfile p = u.poluchitProfil();
        System.out.println("Name: " + p.getName());
        System.out.println("Email: " + p.getEmail());
        System.out.println("Age: " + p.getAge());
        System.out.println("Subscribed: " + (p.isSubscribed() ? "yes" : "no"));
        System.out.println("Signature: " + p.getSignature());
        System.out.println("Link: " + p.getLink());
    }

    private void changeStrategy(UserSubscriber u) {
        System.out.println("Choose: 1)Email 2)SMS 3)Push; add decorators? y/n");
        String kod = skaner.nextLine().trim();
        NotificationStrategy strat = StrategyFactory.create(kod);
        System.out.print("Add logging? (y/n): ");
        if ("y".equalsIgnoreCase(skaner.nextLine().trim())) strat = new LoggingDecorator(strat);
        System.out.print("Translate to RU? (y/n): ");
        if ("y".equalsIgnoreCase(skaner.nextLine().trim())) strat = new TranslationDecorator(strat, "ru");
        u.setStrategiya(strat);
        System.out.println("Strategy updated");
    }

    private void toggleSubscription(UserSubscriber u) {
        if (u.poluchitProfil().isSubscribed()) {
            menedzherPolzovateley.unsubscribe(u);
            System.out.println("Unsubscribed");
        } else {
            menedzherPolzovateley.subscribe(u);
            System.out.println("Subscribed");
        }
    }

    private void viewFeedForUser(UserSubscriber u) {
        List<News> vse = menedzherNovostey.getAll();
        if (vse.isEmpty()) { System.out.println("No news"); return; }
        for (News n : vse) {
            System.out.println(n.getId() + " | [" + n.getCategory() + "] " + n.getTitle());
        }
    }

    private void readById(UserSubscriber u) {
        System.out.print("Enter id: ");
        int id = Integer.parseInt(skaner.nextLine().trim());
        News n = menedzherNovostey.findById(id);
        if (n == null) { System.out.println("No such"); return; }
        System.out.println("=== " + n.getTitle() + " ===");
        System.out.println(n.getText());
        u.poluchitProfil().addHistory(id);
    }

    private void bookmarkById(UserSubscriber u) {
        System.out.print("Enter id: ");
        int id = Integer.parseInt(skaner.nextLine().trim());
        u.poluchitProfil().addBookmark(id);
        System.out.println("Bookmarked");
    }

    private void viewBookmarks(UserSubscriber u) {
        System.out.println("Bookmarks: " + u.poluchitProfil().getBookmarks());
    }

    private void viewHistory(UserSubscriber u) {
        System.out.println("History: " + u.poluchitProfil().getHistory());
    }

    private void viewNotifications(UserSubscriber u) {
        System.out.println("Notifications log:");
        for (String s : u.getLogUvedomleniy()) System.out.println("- " + s);
    }

    private void prosmotrNovosteyGost() {
        List<News> vse = menedzherNovostey.getAll();
        for (News n : vse) System.out.println(n.getId() + " | [" + n.getCategory() + "] " + n.getTitle());
        System.out.print("Enter id to read or 0 to back: ");
        String line = skaner.nextLine().trim();
        try {
            int id = Integer.parseInt(line);
            if (id == 0) return;
            News n = menedzherNovostey.findById(id);
            if (n == null) { System.out.println("No such"); return; }
            System.out.println(n.getText());
        } catch (NumberFormatException ex) {
            System.out.println("Invalid");
        }
    }

    private void adminDobavitNovost() {
        System.out.print("Admin key: ");
        String key = skaner.nextLine().trim();
        if (!ADMIN_KEY.equals(key)) { System.out.println("Wrong"); return; }
        System.out.print("Category (SPORT/POLITICS/MAIN): ");
        String cat = skaner.nextLine().trim();
        System.out.print("Title: ");
        String title = skaner.nextLine().trim();
        System.out.print("Text: ");
        String txt = skaner.nextLine().trim();
        menedzherNovostey.publishNews(cat, title, txt);
        System.out.println("Published");
    }
}
