import javax.swing.*;
import java.awt.event.*;

public class MouseEvent{
    public static void main(String[] args) {

        JFrame frame = new JFrame("MouseEvent ");
        frame.setSize(300, 300);


        JButton button = new JButton("Click Me");



        button.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(frame, "Button Clicked with Mouse!");
            }
        });


        frame.add(button);
        frame.setVisible(true);
    }
}



