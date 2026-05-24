public class NotificationSender
{

    private int senderId;

    public int getSenderId()
    {
        return senderId;
    }

    public void setSenderId(int senderId)
    {
        this.senderId = senderId;
    }

    public boolean send(User user, Notification notification, String channel)
    {
        System.out.println("Notification sent via " + channel);
        return true;
    }
}