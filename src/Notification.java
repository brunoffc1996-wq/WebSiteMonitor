public class Notification
{

    private int notificationId;
    private String message;

    public int getNotificationId()
    {
        return notificationId;
    }

    public void setNotificationId(int notificationId)
    {
        this.notificationId = notificationId;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage()
    {
        return message;
    }

    public String createMessage(String websiteUrl)
    {
        message = "Update detected on: " + websiteUrl;
        return message;
    }
}