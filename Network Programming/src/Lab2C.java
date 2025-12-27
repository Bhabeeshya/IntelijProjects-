import java.net.*;

public class Lab2C {
    public static void main(String[] args) {
        try {
            // a) First pair of URLs
            URL url1a = new URL("http://www.example.org/");
            URL url1b = new URL("http://example.org/");

            // b) Second pair of URLs
            URL url2a = new URL("http://www.example.com/index.html#p1");
            URL url2b = new URL("http://www.example.com/index.html#q2");

            // Comparing first pair
            System.out.println("Comparing URLs (a):");
            System.out.println("URL 1: " + url1a);
            System.out.println("URL 2: " + url1b);
            System.out.println("equals()  : " + url1a.equals(url1b));
            System.out.println("sameFile(): " + url1a.sameFile(url1b));
            System.out.println();

            // Comparing second pair
            System.out.println("Comparing URLs (b):");
            System.out.println("URL 1: " + url2a);
            System.out.println("URL 2: " + url2b);
            System.out.println("equals()  : " + url2a.equals(url2b));
            System.out.println("sameFile(): " + url2a.sameFile(url2b));

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        }
    }
}

