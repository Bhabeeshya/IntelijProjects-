import java.net.*;
import java.io.*;

public class Lab2G {
    public static void main(String[] args) {
        try {
            // Encode the search query
            String query = URLEncoder.encode("Java networking", "UTF-8");

            // Construct the full URL for the GET request
            URL u = new URL("https://www.google.com/search?q=" + query);

            // Open a connection and get the input stream
            InputStream in = new BufferedInputStream(u.openStream());
            Reader r = new InputStreamReader(in);

            // Read and display the first 300 characters
            int c;
            int count = 0;
            System.out.println("---- First 300 characters of HTML response ----");
            while ((c = r.read()) != -1 && count < 300) {
                System.out.print((char) c);
                count++;
            }

            // Close the streams
            r.close();
            in.close();

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        }
    }
}

