public class Notification {

    private int notificationId;
    private String message;

    public String createMessage(String websiteUrl) {
        message = "Update detected on: " + websiteUrl;
        return message;
    }

    public String getMessage() {
        return message;
    }
}