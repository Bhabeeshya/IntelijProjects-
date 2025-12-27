import javax.swing.*;
import java.awt.*;

public class GraphicsDisplay extends Canvas{
    public void paint(Graphics g){
        g.drawRect(10,50,150,50);
//        g.drawLine(10,50,150,50);
        setBackground(Color.red);
        g.setFont(new Font("Times New Roman",Font.BOLD,20));
        g.drawString("Hello",10,50);
        g.fillRect(10,50,150,50);
    }

    public  static void main(String[] args) {
        GraphicsDisplay graphics = new GraphicsDisplay();
        JFrame jFrame = new JFrame("GraphicsDisplay");
        jFrame.add(graphics);
        jFrame.setSize(400,400);
        jFrame.setVisible(true);
    }
}
