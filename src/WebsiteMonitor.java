import java.util.ArrayList;
import java.util.List;

public class WebsiteMonitor implements Subject {

    private List<Website> websites;
    private ComparisonStrategy strategy;

    public WebsiteMonitor() {
        websites = new ArrayList<>();
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void setStrategy(ComparisonStrategy strategy) {
        this.strategy = strategy;
    }

    public void addWebsite(String url, String content) {
        websites.add(new Website(url, content));
    }

    private Website findWebsite(String url) {
        for (Website website : websites) {
            if (website.getUrl().equals(url)) {
                return website;
            }
        }

        return null;
    }

    public void checkWebsite(String url, String newContent) {
        Website website = findWebsite(url);

        if (website == null) {
            System.out.println("Website not found: " + url);
            return;
        }

        if (strategy == null) {
            System.out.println("No strategy selected.");
            return;
        }

        String oldContent = website.getContent();

        if (strategy.isDifferent(oldContent, newContent)) {
            website.setContent(newContent);

            System.out.println("Update detected on: " + url);

            notifyObservers(url);
        } else {
            System.out.println("No update detected on: " + url);
        }
    }

    @Override
    public void notifyObservers(String websiteUrl) {
        for (Observer observer : observers) {
            observer.update(websiteUrl);
        }
    }
}