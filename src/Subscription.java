public class Subscription

{

        private int subscriptionId;
        private String websiteUrl;
        private boolean active;

    public int getSubscriptionId()
    {
        return subscriptionId;
    }

    public void setSubscriptionId(int subscriptionId)
    {
        this.subscriptionId = subscriptionId;
    }

    public String getWebsiteUrl()
    {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl)
    {
        this.websiteUrl = websiteUrl;
    }

    public void setActive(boolean active)
    {
        this.active = active;
    }

    public Subscription(int subscriptionId, String websiteUrl, boolean active)
        {

            this.subscriptionId = subscriptionId;
            this.websiteUrl = websiteUrl;
            this.active = active;
        }

        public void updateUrl(String newUrl)
        {
            this.websiteUrl = newUrl;
        }

        public void deactivate()
        {
            active = false;
        }

        public boolean isActive()
        {
            return active;
        }

}
