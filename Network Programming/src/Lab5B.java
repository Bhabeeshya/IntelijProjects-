import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class Lab5B {

    public static final int PORT = 5000;  // You can change to any free port

    public static void main(String[] args) {

        System.out.println("Daytime Server running on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {
                // Wait for a client to connect
                Socket client = serverSocket.accept();
                System.out.println("Client connected from: " + client.getInetAddress());

                // Send current date & time to the client
                PrintWriter out = new PrintWriter(
                        new OutputStreamWriter(client.getOutputStream()), true
                );

                out.println(new Date().toString());

                // Close client connection after sending time
                client.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

