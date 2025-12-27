import javax.swing.*;
import java.awt.*;

public class SwingForm {
    public static void main(String[]args){
        JFrame jframe =new JFrame("Frame");
        JLabel label=new JLabel("Name");
//        label.setBounds(100,100,100,50);
        JLabel label2=new JLabel("Age");
//        label2.setBounds(100,150,100,50);

        JTextField name=new JTextField(20);
//        name.setBounds(100,200,100,50);
        JTextField age=new JTextField(20);
//        age.setBounds(100,250,100,50);

        JButton submit=new JButton("submit");
       // submit.setBounds(100,300,100,50);
//        JButton cancel=new JButton("Cancel");

        jframe.add(label);
        jframe.add(name);
        jframe.add(label2);
        jframe.add(age);
        jframe.add(submit);
//        jframe.add(cancel);

        jframe.setLayout(new FlowLayout(FlowLayout.LEFT));
        jframe.setLayout(new GridLayout(3,2,5,5));
//        jframe.setLayout(new BoxLayout(jframe.getContentPane(),BoxLayout.Y_AXIS));
//        jframe.add(label,BorderLayout.WEST);
//        jframe.add(label2,BorderLayout.CENTER);
        jframe.setSize(400,400);
        jframe.setVisible(true);

    }
}
