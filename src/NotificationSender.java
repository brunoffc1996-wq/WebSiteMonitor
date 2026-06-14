public class NotificationSender {

    public boolean send(User user, Notification notification, String channel) {
        System.out.println("Notification sent to " + user.getEmail() + " via " + channel);
        return true;
    }
}