import java.util.ArrayList;
import java.util.List;

public class User implements Observer {

    private String userId;
    private String name;
    private String email;
    private NotificationPreference preference;
    private List<Subscription> subscriptions = new ArrayList<>();

    public User(String userId, String name, String email, NotificationPreference preference) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.preference = preference;
    }

    public void subscribe(String websiteUrl) {
        subscriptions.add(new Subscription(websiteUrl, true));
    }

    @Override
    public void update(String websiteUrl) {

        for (Subscription subscription : subscriptions) {

            if (subscription.isActive()
                    && subscription.getWebsiteUrl().equals(websiteUrl)) {

                Notification notification = new Notification();
                notification.createMessage(websiteUrl);

                NotificationSender sender = new NotificationSender();
                sender.send(this, notification, preference.getChannel());

                System.out.println(name + " received notification for " + websiteUrl);
            }
        }
    }

    public String getEmail() {
        return email;
    }
}