package SocketForClient;
import java.io.*;
import java.net.Socket;
import java.net.Socket;
public class SocketClient {
    public static final String SERVER = "localhost";
    public static final int PORT = 8080;
    public static final int TIMEOUT = 15000;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER, PORT)) {
            socket.setSoTimeout(TIMEOUT);
            InputStream in = socket.getInputStream();
            StringBuilder builder = new StringBuilder();
            InputStreamReader reader = new InputStreamReader(in, "ASCII");
            for (int c = reader.read(); c != -1; c = reader.read()) {
                builder.append((char) c);
            }
            System.out.println(builder);
        } catch (IOException ex) {
            System.err.println("Could not connect to:" + SERVER);
        }
    }
}





