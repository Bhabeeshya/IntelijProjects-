package SocketForClient;
import java.io.IOException;
import java.net.Socket;

import static SocketForClient.SocketClient.SERVER;

public class SocketInfo {
    public static final String Server = "time-a-g.nist.gov";
    public static final int PORT = 13;
    public static void main(String[] args) {
        try (Socket socket = new Socket (SERVER, PORT)) {
            System.out.println("Socket info:");
            System.out.println("Connected to:"+socket.getRemoteSocketAddress());
            System.out.println("Port:"+socket.getPort());
            System.out.println("From Port:"+socket.getLocalPort());
            System.out.println("Of:"+socket.getLocalSocketAddress());
        }catch (IOException ex) {
            System.err.println("Error connecting to:"+SERVER);
        }
    }
}

