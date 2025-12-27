import java.net.*;

public class Lab2B {
    public static void main(String[] args) {
        try {
            // Given URL
            URL url = new URL("https://admin@www.example.com:8080/student.html?id=788#top");

            // Printing all parts of the URL
            System.out.println("Full URL: " + url);
            System.out.println("Protocol  : " + url.getProtocol());
            System.out.println("Host      : " + url.getHost());
            System.out.println("Port      : " + url.getPort());
            System.out.println("User Info : " + url.getUserInfo());
            System.out.println("Path      : " + url.getPath());
            System.out.println("Query     : " + url.getQuery());
            System.out.println("Fragment  : " + url.getRef());

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        }
    }
}

