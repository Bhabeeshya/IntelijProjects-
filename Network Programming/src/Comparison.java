import java.net.URI;

public class Comparison {
    public static void main(String[] args) throws Exception{
        URI u1 = new URI("https://www.example.com/A");
        URI u2 = new URI("https://www.example.com/%41");
        System.out.println(u1.equals(u2));

        URI a = new URI("HTTP://www.EXAMPLE.com/path");
        URI b = new URI("HTTP://www.example.com/path");
        System.out.println(a.equals(b));

        URI x = new URI("https://www.example.com/a");
        URI y = new URI("https://www.example.com/b");
        System.out.println(x.compareTo(y)<0);
    }
}
