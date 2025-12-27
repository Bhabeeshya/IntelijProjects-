import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Lab5A {
    public static void main(String[] args) {
        final int PORT = 5000;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started. Listening on port " + PORT + "...");

            while (true) {
                // Wait for a client to connect
                Socket clientSocket = serverSocket.accept();

                // Print client connection details
                System.out.println("Client connected from: " + clientSocket.getInetAddress());

                // Close the client socket if you don't need further communication
                clientSocket.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

