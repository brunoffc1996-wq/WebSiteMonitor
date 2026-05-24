public class WebsiteMonitor
{

    private int monitorId;

    public int getMonitorId()
    {
        return monitorId;
    }

    public void setMonitorId(int monitorId)
    {
        this.monitorId = monitorId;
    }

    public boolean checkWebsite(Subscription subscription)
    {
        return true;
    }

    public boolean detectUpdate(String oldContent, String newContent)
    {
        return !oldContent.equals(newContent);
    }
}
