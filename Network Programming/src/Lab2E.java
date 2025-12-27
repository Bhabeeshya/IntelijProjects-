import java.net.*;

public class Lab2E{
    public static void main(String[] args) {
        try {
            // 1️⃣ A standard HTTP URI
            URI uri1 = new URI("http://www.example.org/student?id=90#today");

            // 2️⃣ A mailto URI
            URI uri2 = new URI("mailto:info@example.com");

            // 3️⃣ A URN (Uniform Resource Name)
            URI uri3 = new URI("urn:isbn:0-395-36341-1");

            // Print details for each URI
            System.out.println("------ URI 1 ------");
            printURIDetails(uri1);

            System.out.println("\n------ URI 2 ------");
            printURIDetails(uri2);

            System.out.println("\n------ URI 3 ------");
            printURIDetails(uri3);

        } catch (URISyntaxException e) {
            System.out.println("Invalid URI: " + e.getMessage());
        }
    }

    // Helper method to print all URI components
    public static void printURIDetails(URI uri) {
        System.out.println("URI: " + uri);
        System.out.println("Scheme      : " + uri.getScheme());
        System.out.println("Authority   : " + uri.getAuthority());
        System.out.println("Host        : " + uri.getHost());
        System.out.println("Port        : " + uri.getPort());
        System.out.println("Path        : " + uri.getPath());
        System.out.println("Query       : " + uri.getQuery());
        System.out.println("Fragment    : " + uri.getFragment());
        System.out.println("User Info   : " + uri.getUserInfo());
        System.out.println("Is Absolute : " + uri.isAbsolute());
        System.out.println("Is Opaque   : " + uri.isOpaque());
    }
}

