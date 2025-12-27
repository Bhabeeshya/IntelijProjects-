import java.net.*;

public class SpamCheck {

    public static final String BANNER = "=== Spamhaus IP Blacklist Checker ===";
    public static final String BLACKHOLE = "zen.spamhaus.org";

    private static boolean isSpammer(String ip) {
        try {
            String[] parts = ip.split("\\.");
            if (parts.length != 4) {
                System.err.println("Invalid IP format: " + ip);
                return false;
            }

            String query = parts[3] + "." + parts[2] + "." + parts[1] + "." + parts[0] + "." + BLACKHOLE;

            InetAddress.getByName(query);
            return true;
        } catch (UnknownHostException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java SpamCheck <IP1> <IP2> ...");
            return;
        }

        System.out.println(BANNER);
        System.out.printf("%-17s | %s%n", "Host", "Status");
        System.out.println("---------------------");

        for (String ip : args) {
            if (isSpammer(ip)) {
                System.out.printf("%-17s | %s%n", ip, "Spammer");
            } else {
                System.out.printf("%-17s | %s%n", ip, "Legitimate");
            }
        }
    }
}