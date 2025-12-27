import java.util.*;
import java.io.*;
import java.net.*;

public class IfModifiedSince {
    public static void main(String[] args) throws IOException {

        Date today = new Date();
        long milisecondperday = 24 * 60 * 60 * 1000;

        try {
            URL u = new URL("https://www.google.com");
            URLConnection uc = u.openConnection();

            System.out.println("Original If-Modified-Since: " + new Date(uc.getIfModifiedSince()));

            // Set If-Modified-Since to 1 day earlier
            uc.setIfModifiedSince(today.getTime() - milisecondperday);

            System.out.println("Will retrieve file: " + new Date(uc.getIfModifiedSince()));

        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
