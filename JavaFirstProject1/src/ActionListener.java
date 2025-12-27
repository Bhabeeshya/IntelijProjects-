import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseListener;

public class ActionListener {
    public static void  main(String[] args) {
        JFrame frame = new JFrame("Frame");
        JLabel label1 =new JLabel("Name");
        JLabel label2 = new JLabel("Email");

        JTextField name = new JTextField("",10);
        JTextField email = new JTextField("",10);

        JButton submit = new JButton("Submit");

        frame.add(label1);
        frame.add(name);
        frame.add(label2);
        frame.add(email);
        frame.add(submit);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT));

        frame.setSize(400,400);
        frame.setVisible(true);

//        submit.addActionListener(e -> {
//            JOptionPane.showMessageDialog(null,"Welcome :: " + name.getText());
//        });

//        frame.addMouseListener(new MouseListener() {
//
//        });


        }
}
