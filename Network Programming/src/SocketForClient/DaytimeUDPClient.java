package SocketForClient;
import java.net.*;
import java.io.*;
public class DaytimeUDPClient {
    private static final String HOSTNAME = "172.16.0.74";
    private static final int PORT = 8080;
    public static void main(String[] args) {
        try(DatagramSocket socket = new DatagramSocket(0)){
            socket.setSoTimeout(1000);
            InetAddress host = InetAddress.getByName(HOSTNAME);
            DatagramPacket request = new DatagramPacket(new byte[1], 1, host, PORT);
            DatagramPacket response = new DatagramPacket(new byte[1024], 1024);
            socket.send(request);
            socket.receive(response);

            String result = new String(response.getData(), 0, response.getLength(),"US-ASCII");
            System.out.println(result);
        }catch (IOException ex){
            ex.printStackTrace();
        }
    }
}
