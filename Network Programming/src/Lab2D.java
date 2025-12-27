import java.net.*;
import java.io.*;

public class Lab2D {
    public static void main(String[] args) {
        try {
            URL u = new URL("https://www.example.com");
            InputStream in = new BufferedInputStream(u.openStream());
            Reader r = new InputStreamReader(in);



            int c;
            int count = 0;
            System.out.println("---- First 300 characters of the web page ----");
            while ((c = r.read()) != -1 && count < 300) {
                System.out.print((char) c);
                count++;
            }

            r.close();
            in.close();
        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        }
    }
}
