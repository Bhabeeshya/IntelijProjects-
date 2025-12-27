import java.net.*;

public class Lab2M {
    public static void main(String[] args) {
        try {
            // Create a URI with special characters (non-ASCII)
            URI u = new URI("https://example.com/über?city=Zürich");

            // Print different representations
            System.out.println("toString()       : " + u.toString());
            System.out.println("toExternalForm() : " + u.toString()); // same as toString()
            System.out.println("toASCIIString()  : " + u.toASCIIString());

        } catch (URISyntaxException e) {
            System.out.println("Invalid URI: " + e.getMessage());
        }
    }
}

