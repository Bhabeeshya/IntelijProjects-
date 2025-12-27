import java.net.*;
import java.io.*;

public class Lab2J {

    // Custom Authenticator subclass
    static class MyAuthenticator extends Authenticator {
        @Override
        protected PasswordAuthentication getPasswordAuthentication() {
            System.out.println("Requesting authentication for: " + getRequestingHost()
                    + ":" + getRequestingPort());

            // Create PasswordAuthentication
            char[] password = "Admin@123".toCharArray();
            PasswordAuthentication pa = new PasswordAuthentication("admin", password);

            // Clear the password array for security
            java.util.Arrays.fill(password, '0');

            return pa;
        }
    }

    public static void main(String[] args) {
        try {
            // Step 1: Install custom Authenticator
            Authenticator.setDefault(new MyAuthenticator());

            // Step 2: URL that requires HTTP authentication
            URL url = new URL("http://httpbin.org/basic-auth/admin/Admin@123");

            // Step 3: Open connection (Authenticator will be used automatically)
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            // Step 4: Read response
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            System.out.println("---- Response ----");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (IOException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}

