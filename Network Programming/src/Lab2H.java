import java.net.*;
import java.io.*;

public class Lab2H {
    public static void main(String[] args) {
        try {
            // Step 1: Configure proxy settings
            System.setProperty("http.proxyHost", "127.0.0.1");
            System.setProperty("http.proxyPort", "3020");

            System.out.println("Proxy configured: 127.0.0.1:3020");

            // Step 2: Try connecting to a URL
            URL u = new URL("https://www.example.com");
            URLConnection conn = u.openConnection();

            // Open and read a few characters to verify connection
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            int count = 0;
            System.out.println("\n---- Reading from website ----");
            while ((line = br.readLine()) != null && count < 5) { // Read only 5 lines
                System.out.println(line);
                count++;
            }
            br.close();

        } catch (IOException e) {
            // Step 3: Print error if connection fails
            System.out.println("\n⚠️ Connection failed: " + e.getMessage());
        } finally {
            // Step 4: Clear proxy settings to restore defaults
            System.clearProperty("http.proxyHost");
            System.clearProperty("http.proxyPort");
            System.out.println("\nProxy settings cleared.");
        }
    }
}

