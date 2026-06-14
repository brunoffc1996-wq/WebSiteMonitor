public class Main {

    public static void main(String[] args) {

        WebsiteMonitor monitor = new WebsiteMonitor();

        NotificationPreference email = new NotificationPreference();
        email.setChannel("Email");
        email.setFrequency("Daily");

        NotificationPreference sms = new NotificationPreference();
        sms.setChannel("SMS");
        sms.setFrequency("Immediate");

        User bruno = new User("1", "Bruno", "bruno@gmail.com", email);
        User lais = new User("2", "Lais", "lais@gmail.com", sms);

        bruno.subscribe("https://learninghowtococde.com");
        bruno.subscribe("https://sge.de.com");
        bruno.subscribe("https://sportclubrecife.com.br");
        bruno.subscribe("https://frankfurtuas.com");

        lais.subscribe("https://learninghowtococde.com");
        lais.subscribe("https://frankfurtuas.de");
        lais.subscribe("https://sportclubrecife.com.br");

        monitor.addObserver(bruno);
        monitor.addObserver(lais);

        monitor.addWebsite(
                "https://learninghowtococde.com",
                "<html><body>Hello</body></html>");

        monitor.addWebsite(
                "https://sge.de.com",
                "<html><body>News</body></html>");

        monitor.addWebsite(
                "https://sportclubrecife.com.br",
                "<html><body>Price: 10</body></html>");

        monitor.addWebsite(
                "https://frankfurtuas.de",
                "<html><body>Status OK</body></html>");

        monitor.addWebsite(
                "https://frankfurtuas.com",
                "<html><body>Prüfungswoche</body></html>"
        );



        // STRATEGY 1
        System.out.println("\n=== HTML CONTENT STRATEGY ===");

        monitor.setStrategy(new HtmlContentStrategy());

        monitor.checkWebsite(
                "https://learninghowtococde.com",
                "<html><body>Hello Updated</body></html>"
        );


        System.out.println("\n=== CONTENT SIZE STRATEGY ===");

        monitor.setStrategy(new ContentSizeStrategy());

        monitor.checkWebsite(
                "https://sge.de.com",
                "<html><body>Breaking News Today!!!</body></html>"
        );

        System.out.println("\n=== TEXT CONTENT STRATEGY ===");

        monitor.setStrategy(new TextContentStrategy());

        monitor.checkWebsite(
                "https://sportclubrecife.com.br",
                "<div>Price: 20</div>"
        );
    }
}