import java.net.CookiePolicy;
import java.net.HttpCookie;
import java.net.URI;

public class Lab3B implements CookiePolicy {

    @Override
    public boolean shouldAccept(URI uri, HttpCookie cookie) {
        String domain = cookie.getDomain();

        // Normalize domain (lowercase and remove leading dot)
        if (domain != null) {
            domain = domain.toLowerCase().startsWith(".")
                    ? domain.substring(1)
                    : domain.toLowerCase();
        }

        // Block cookies from .gov domains
        if (domain != null && domain.endsWith(".gov")) {
            System.out.println(" Blocked cookie from: " + domain);
            return false; // reject the cookie
        }

        // Allow all other cookies
        System.out.println("✔ Accepted cookie from: " + domain);
        return true;
    }

    // Example usage
    public static void main(String[] args) throws Exception {
        CookiePolicy policy = new Lab3B();

        // Test cookies
        HttpCookie govCookie = new HttpCookie("test", "123");
        govCookie.setDomain(".whitehouse.gov");

        HttpCookie normalCookie = new HttpCookie("session", "xyz");
        normalCookie.setDomain(".example.com");

        URI dummyUri = new URI("http://example.com");

        System.out.println("Gov cookie accepted? " + policy.shouldAccept(dummyUri, govCookie));
        System.out.println("Normal cookie accepted? " + policy.shouldAccept(dummyUri, normalCookie));
    }
}