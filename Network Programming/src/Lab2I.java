import java.net.*;
import java.io.*;
import java.util.*;

public class Lab2I {

    // Custom ProxySelector class
    static class MyProxySelector extends ProxySelector {

        private Proxy defaultProxy;

        public MyProxySelector() {
            // Define the proxy (localhost:8080)
            defaultProxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", 8080));
        }

        @Override
        public List<Proxy> select(URI uri) {
            // Called whenever a connection is made — decide if we use proxy or not
            System.out.println("Selecting proxy for URI: " + uri);

            if (uri.getPath() != null && uri.getPath().startsWith("/confidential")) {
                System.out.println("→ Using proxy for: " + uri.getPath());
                return Arrays.asList(defaultProxy);
            } else {
                System.out.println("→ Direct connection for: " + uri.getPath());
                return Arrays.asList(Proxy.NO_PROXY);
            }
        }

        @Override
        public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
            System.out.println("Proxy connection failed for URI: " + uri + " - " + ioe.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            // Step 1: Install our custom ProxySelector
            ProxySelector.setDefault(new MyProxySelector());

            // Step 2: Test URLs
            URL normalURL = new URL("https://www.example.com/public/data.html");
            URL confidentialURL = new URL("https://www.example.com/confidential/secret.html");

            // Step 3: Try connecting (proxy used only for /confidential)
            openURL(normalURL);
            openURL(confidentialURL);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Helper method to open a URL and read a few characters
    public static void openURL(URL url) {
        System.out.println("\nConnecting to: " + url);
        try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()))) {
            String line = br.readLine();
            System.out.println("Connection successful! First line: " + line);
        } catch (IOException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}

