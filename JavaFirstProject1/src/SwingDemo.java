import javax.swing.*;
import java.awt.*;

public class SwingDemo {
public static void main(String args[]){
    JFrame jFrame = new JFrame("SwingDemo");
    JPanel jPanelobj = new JPanel();

    JLabel nameLabel = new JLabel("Name:");
    JLabel passwordLabel= new JLabel("Password:");

    JTextField nameField = new JTextField(20);
    JTextField passwordField  = new JTextField (20);

    JButton button = new JButton("Submit");

    jPanelobj.setLayout(new FlowLayout());

    jFrame.add(jPanelobj);
    jPanelobj.add(nameLabel);
    jPanelobj.add(nameField);
    jPanelobj.add(passwordLabel);
    jPanelobj.add(passwordField);
    jPanelobj.add(button);


    jFrame.setSize(300,400);
    jFrame.setVisible(true);
}

}
