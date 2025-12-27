import java.net.URL;
public class URLComparison {
    public static void main(String[] args) {
        try{
            URL u1 = new URL ("http://www.example.org/");
            URL u2 = new URL ("http://www.example.org/");
            System.out.println(u1.equals(u2));

            URL a = new URL ("http://www.example.com/index.html#p1");
            URL b = new URL ("http://www.example.com/index.html#q2");
            System.out.println(a.equals(b));
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
