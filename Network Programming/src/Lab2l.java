import java.net.*;

public class Lab2l {
    public static void main(String[] args) {
        try {
            // Step 1: Create a URL
            URL url = new URL("https://example.com/");
            System.out.println("Original URL: " + url);

            // Step 2: Convert URL to URI
            URI uri = url.toURI();
            System.out.println("Converted to URI: " + uri);

            // Step 3: Convert URI back to URL
            URL backToURL = uri.toURL();
            System.out.println("Converted back to URL: " + backToURL);

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        } catch (URISyntaxException e) {
            System.out.println("Invalid URI syntax: " + e.getMessage());
        }
    }
}

