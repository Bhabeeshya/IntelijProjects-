import java.net.*;

public class Lab2A {
    public static void main(String[] args) {
        try {
            // 1️⃣ Constructor: URL(String spec)
            URL url1 = new URL("https://example.com/");
            System.out.println("URL 1: " + url1);

            // 2️⃣ Constructor: URL(String protocol, String host, String file)
            URL url2 = new URL("http", "example.com", "/index.html#top");
            System.out.println("URL 2: " + url2);

            // 3️⃣ Constructor: URL(String protocol, String host, int port, String file)
            URL url3 = new URL("http", "example.com", 8080, "/index.html#top");
            System.out.println("URL 3: " + url3);

            // 4️⃣ Constructor: URL(URL context, String spec)
            URL baseURL = new URL("https://example.com/docs/");
            URL url4 = new URL(baseURL, "../help.html");
            System.out.println("URL 4: " + url4);

            // ✅ Example of a valid relative URL using base
            URL url5 = new URL(baseURL, "page2.html");
            System.out.println("URL 5: " + url5);

            // ❌ Example of an invalid URL
            try {
                URL invalidUrl = new URL("ht@tp://bad_url");
                System.out.println("Invalid URL: " + invalidUrl);
            } catch (MalformedURLException e) {
                System.out.println("Caught Exception (Invalid URL): " + e.getMessage());
            }

        } catch (MalformedURLException e) {
            System.out.println("MalformedURLException occurred: " + e.getMessage());
        }
    }
}

