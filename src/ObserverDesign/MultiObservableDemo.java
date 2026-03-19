package ObserverDesign;

import java.util.*;

// Observer Interface
interface Observer {
    void update(Observable observable, Object data);
}

// Observable (Subject) Interface
interface Observable {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers(Object data);
    String getName();
}

// Base Observable Implementation
abstract class BaseObservable implements Observable {
    protected List<Observer> observers = new ArrayList<>();
    protected String name;

    public BaseObservable(String name) {
        this.name = name;
    }

    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println(observer.getClass().getSimpleName() +
                    " subscribed to " + name);
        }
    }

    @Override
    public void detach(Observer observer) {
        if (observers.remove(observer)) {
            System.out.println(observer.getClass().getSimpleName() +
                    " unsubscribed from " + name);
        }
    }

    @Override
    public void notifyObservers(Object data) {
        System.out.println("\n[" + name + "] notifying " +
                observers.size() + " observers...");
        for (Observer observer : observers) {
            observer.update(this, data);
        }
    }

    @Override
    public String getName() {
        return name;
    }
}

// Concrete Observable 1: Stock Price Monitor
class StockPriceObservable extends BaseObservable {
    private String stockSymbol;
    private double currentPrice;

    public StockPriceObservable(String stockSymbol) {
        super("StockPrice-" + stockSymbol);
        this.stockSymbol = stockSymbol;
    }

    public void setPrice(double price) {
        this.currentPrice = price;
        notifyObservers(new StockData(stockSymbol, price));
    }

    public double getCurrentPrice() {
        return currentPrice;
    }
}

// Concrete Observable 2: Weather Station
class WeatherObservable extends BaseObservable {
    private String location;
    private double temperature;
    private double humidity;

    public WeatherObservable(String location) {
        super("Weather-" + location);
        this.location = location;
    }

    public void setWeatherData(double temperature, double humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        notifyObservers(new WeatherData(location, temperature, humidity));
    }
}

// Concrete Observable 3: News Feed
class NewsFeedObservable extends BaseObservable {
    private String category;

    public NewsFeedObservable(String category) {
        super("NewsFeed-" + category);
        this.category = category;
    }

    public void publishNews(String headline, String content) {
        notifyObservers(new NewsData(category, headline, content));
    }
}

// Data Classes
class StockData {
    String symbol;
    double price;
    long timestamp;

    public StockData(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
        this.timestamp = System.currentTimeMillis();
    }
}

class WeatherData {
    String location;
    double temperature;
    double humidity;
    long timestamp;

    public WeatherData(String location, double temperature, double humidity) {
        this.location = location;
        this.temperature = temperature;
        this.humidity = humidity;
        this.timestamp = System.currentTimeMillis();
    }
}

class NewsData {
    String category;
    String headline;
    String content;
    long timestamp;

    public NewsData(String category, String headline, String content) {
        this.category = category;
        this.headline = headline;
        this.content = content;
        this.timestamp = System.currentTimeMillis();
    }
}

// Concrete Observer 1: Mobile App (subscribes to multiple observables)
class MobileAppObserver implements Observer {
    private String userId;

    public MobileAppObserver(String userId) {
        this.userId = userId;
    }

    @Override
    public void update(Observable observable, Object data) {
        System.out.println("\n[MobileApp-" + userId + "] received update from: " +
                observable.getName());

        if (data instanceof StockData) {
            StockData stock = (StockData) data;
            System.out.println("  📈 Stock Alert: " + stock.symbol +
                    " = $" + stock.price);
            sendPushNotification("Stock Update", stock.symbol);
        }
        else if (data instanceof WeatherData) {
            WeatherData weather = (WeatherData) data;
            System.out.println("  🌤️  Weather Update: " + weather.location +
                    " - " + weather.temperature + "°C, " +
                    weather.humidity + "% humidity");
        }
        else if (data instanceof NewsData) {
            NewsData news = (NewsData) data;
            System.out.println("  📰 News: " + news.headline);
        }
    }

    private void sendPushNotification(String title, String message) {
        System.out.println("  📱 Push notification sent: " + title);
    }
}

// Concrete Observer 2: Email Notification Service
class EmailNotificationObserver implements Observer {
    private String email;

    public EmailNotificationObserver(String email) {
        this.email = email;
    }

    @Override
    public void update(Observable observable, Object data) {
        System.out.println("\n[Email-" + email + "] received update from: " +
                observable.getName());

        if (data instanceof StockData) {
            StockData stock = (StockData) data;
            sendEmail("Stock Alert",
                    "Price change: " + stock.symbol + " = $" + stock.price);
        }
        else if (data instanceof WeatherData) {
            WeatherData weather = (WeatherData) data;
            sendEmail("Weather Alert",
                    weather.location + " temperature: " + weather.temperature + "°C");
        }
    }

    private void sendEmail(String subject, String body) {
        System.out.println("  📧 Email sent to " + email + ": " + subject);
    }
}

// Concrete Observer 3: Dashboard (subscribes to all observables)
class DashboardObserver implements Observer {
    private Map<String, Object> latestData = new HashMap<>();

    @Override
    public void update(Observable observable, Object data) {
        System.out.println("\n[Dashboard] updating from: " + observable.getName());

        // Store latest data from each observable
        latestData.put(observable.getName(), data);

        // Update dashboard display
        displayDashboard();
    }

    private void displayDashboard() {
        System.out.println("  📊 Dashboard refreshed with " +
                latestData.size() + " data sources");
    }

    public void showAllData() {
        System.out.println("\n=== DASHBOARD VIEW ===");
        for (Map.Entry<String, Object> entry : latestData.entrySet()) {
            System.out.println("Source: " + entry.getKey());
            System.out.println("Data: " + entry.getValue().getClass().getSimpleName());
        }
    }
}

// Concrete Observer 4: Logger (logs everything)
class LoggerObserver implements Observer {
    @Override
    public void update(Observable observable, Object data) {
        System.out.println("\n[Logger] Logging event from: " + observable.getName());
        System.out.println("  🔍 Timestamp: " + System.currentTimeMillis());
        System.out.println("  🔍 Data Type: " + data.getClass().getSimpleName());
    }
}

// Main Demo
public class MultiObservableDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Multiple Observables with Common Subscribers Demo ===\n");

        // Create multiple observables
        StockPriceObservable appleStock = new StockPriceObservable("AAPL");
        StockPriceObservable googleStock = new StockPriceObservable("GOOGL");
        WeatherObservable delhiWeather = new WeatherObservable("Delhi");
        WeatherObservable mumbaiWeather = new WeatherObservable("Mumbai");
        NewsFeedObservable techNews = new NewsFeedObservable("Technology");

        // Create observers (some subscribe to multiple observables)
        MobileAppObserver mobileUser1 = new MobileAppObserver("User1");
        MobileAppObserver mobileUser2 = new MobileAppObserver("User2");
        EmailNotificationObserver emailService = new EmailNotificationObserver("user@example.com");
        DashboardObserver dashboard = new DashboardObserver();
        LoggerObserver logger = new LoggerObserver();

        System.out.println("\n--- Setting up subscriptions ---");

        // Mobile User 1 subscribes to stocks and Delhi weather
        appleStock.attach(mobileUser1);
        googleStock.attach(mobileUser1);
        delhiWeather.attach(mobileUser1);

        // Mobile User 2 subscribes to only Apple stock and Mumbai weather
        appleStock.attach(mobileUser2);
        mumbaiWeather.attach(mobileUser2);

        // Email service subscribes to all stocks
        appleStock.attach(emailService);
        googleStock.attach(emailService);

        // Dashboard subscribes to EVERYTHING
        appleStock.attach(dashboard);
        googleStock.attach(dashboard);
        delhiWeather.attach(dashboard);
        mumbaiWeather.attach(dashboard);
        techNews.attach(dashboard);

        // Logger subscribes to EVERYTHING
        appleStock.attach(logger);
        googleStock.attach(logger);
        delhiWeather.attach(logger);
        mumbaiWeather.attach(logger);
        techNews.attach(logger);

        // Simulate updates from different observables
        System.out.println("\n\n=== SCENARIO 1: Apple stock price changes ===");
        appleStock.setPrice(150.25);

        Thread.sleep(1000);

        System.out.println("\n\n=== SCENARIO 2: Weather updates (simultaneous) ===");
        delhiWeather.setWeatherData(32.5, 65);
        mumbaiWeather.setWeatherData(28.0, 80);

        Thread.sleep(1000);

        System.out.println("\n\n=== SCENARIO 3: Google stock and Tech news ===");
        googleStock.setPrice(2800.50);
        techNews.publishNews("AI Breakthrough", "New AI model announced...");

        Thread.sleep(1000);

        System.out.println("\n\n=== SCENARIO 4: User1 unsubscribes from Apple ===");
        appleStock.detach(mobileUser1);

        System.out.println("\n\n=== SCENARIO 5: Apple stock changes again ===");
        appleStock.setPrice(152.75);

        // Show dashboard summary
        dashboard.showAllData();
    }
}
