package SocketForClient;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.*;
import java.io.IOException;
public class IntgenClient {
    public static String Host = "loscalhost";
    public static int PORT = 8080;
    public static void main(String[] args)  {
        try {
            SocketAddress address = new InetSocketAddress(Host, PORT);
            SocketChannel client = SocketChannel.open(address);
            ByteBuffer buffer = ByteBuffer.allocate(4);
            IntBuffer view = buffer.asIntBuffer();
            for(int expected =0;;expected++) {
                client.read(buffer);
                int actual = view.get();
                view.rewind();
                buffer.clear();
                if(actual!=expected) {
                    System.out.println("Error"+expected+";was"+actual);
                    break;
                }
                System.out.println(actual);
            }
        }catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
