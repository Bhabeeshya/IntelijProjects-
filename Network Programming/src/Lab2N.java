import java.net.*;

public class Lab2N {
    public static void main(String[] args) {
        // 1️⃣ Invalid URL example
        try {
            URL badURL = new URL("http//missingcolon.com"); // Missing colon after http
            System.out.println("URL created: " + badURL);
        } catch (MalformedURLException e) {
            System.out.println("Caught MalformedURLException: " + e.getMessage());
        }

        // 2️⃣ Invalid URI example
        try {
            URI badURI = new URI("https://exa mple.com"); // Space in URI
            System.out.println("URI created: " + badURI);
        } catch (URISyntaxException e) {
            System.out.println("Caught URISyntaxException: " + e.getMessage());
        }

        // 3️⃣ Another invalid URL example
        try {
            URL anotherBadURL = new URL("ftp://invalid-url^name.com");
            System.out.println("URL created: " + anotherBadURL);
        } catch (MalformedURLException e) {
            System.out.println("Caught MalformedURLException: " + e.getMessage());
        }

        // 4️⃣ Another invalid URI example
        try {
            URI anotherBadURI = new URI("http://example.com/über space");
            System.out.println("URI created: " + anotherBadURI);
        } catch (URISyntaxException e) {
            System.out.println("Caught URISyntaxException: " + e.getMessage());
        }
    }
}

