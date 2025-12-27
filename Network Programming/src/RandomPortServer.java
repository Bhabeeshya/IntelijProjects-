import java.io.IOException;
import java.net.ServerSocket;


public class RandomPortServer {
    public static void main(String[] args) {
        try{
            ServerSocket server = new ServerSocket(0);
            System.out.println("Server Started:"+server.getLocalPort());
        }catch (IOException e){
            System.err.println(e);
        }
    }
}
