
import java.io.*;
import java.net.*;

public class URLExample {
    public static void main(String[] args) {
        try {
            URL u = new URL("http://www.chatgpt.com/");


            try (InputStream in = new BufferedInputStream(u.openStream());
                 Reader r = new InputStreamReader(in)) {

                int c;
                while ((c = r.read()) != -1) {
                    System.out.print((char) c);
                }
            }

        } catch (MalformedURLException ex) {
            System.err.println(ex);
        } catch (IOException e) {
          throw new RuntimeException(e);
        }
    }
}
