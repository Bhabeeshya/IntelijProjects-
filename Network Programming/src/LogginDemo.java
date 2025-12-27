import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LogginDemo {
    private final static Logger LOGGER = Logger.getLogger(LogginDemo.class.getName());
    public static void main(String[] args) {
        try{
            int result = 10/0;
            System.out.println("result is " + result);
        }catch(ArithmeticException e){
            LOGGER.log(Level.WARNING, "Error", e);
            LOGGER.info(new Date()+":"+e);
        }
    }
}
