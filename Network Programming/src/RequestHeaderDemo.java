import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

import static java.awt.SystemColor.text;

public class RequestHeaderDemo {
    public static void main(String[] args)  {
        try {
            URL url = new URL("https://www.baidu.com/");
            URLConnection uc = url.openConnection();

            uc.setRequestProperty("User-Agent", "MysimpleClient/2.0");
            uc.setRequestProperty("Accept","text");


            Map<String,List<String>> headers = uc.getRequestProperties();
            for(Map.Entry<String,List<String>> entry : headers.entrySet()){

            System.out.println(entry.getKey()+":"+entry.getValue());
                uc.getInputStream().close();
            }
        } catch(IOException ex){
            ex.printStackTrace();

        }
    }
}
