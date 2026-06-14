public class Subscription {

    private String websiteUrl;
    private boolean active;

    public Subscription(String websiteUrl, boolean active) {
        this.websiteUrl = websiteUrl;
        this.active = active;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        active = false;
    }
}