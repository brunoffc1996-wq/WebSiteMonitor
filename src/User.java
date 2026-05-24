public class User
{
        private String userId;
        private String name;
        private String email;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Subscription register(String url, NotificationPreference preference)
        {
            return new Subscription(1, url, true);
        }

        public boolean modifySub(int subscriptionId, String newUrl, NotificationPreference newPreference)
        {
            return true;
        }

        public boolean cancelSub(int subscriptionId)
        {
            return true;
        }

}
