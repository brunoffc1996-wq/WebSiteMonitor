public class Main {

    public static void main(String[] args) {
        // here I am creating the Notification Preference
        NotificationPreference preference = new NotificationPreference();

        preference.setFrequency("Daily");
        preference.setChannel("Email");

        // / here I am creating the user
        User user = new User();

        Subscription subscription = user.register("https://frankfurt-university.com", preference);

        // here I am creating the  website monitor
        WebsiteMonitor monitor = new WebsiteMonitor();

        // noow we neeed to simulate a website update
        boolean updated = monitor.detectUpdate("old Content", "new Content");

        // here we a send a notification if a update happended
        if(updated) {

            Notification notification = new Notification();

            notification.createMessage("https://frankfurt-university.com");

            NotificationSender sender = new NotificationSender();

            sender.send(user, notification, preference.getChannel());

            System.out.println(notification.getMessage());
        }
    }
}