import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdjustmentEvent {
    public static void main(String[] args) {

        JFrame frame = new JFrame("AdjustmentEvent");
        frame.setSize(300, 300);
        frame.setLayout(new FlowLayout());


        JScrollBar scrollBar = new JScrollBar(JScrollBar.VERTICAL, 0, 10, 0, 15);


        scrollBar.addAdjustmentListener(e ->
                JOptionPane.showMessageDialog(frame, "Scrollbar Value: " + e.getValue())
        );

        frame.add(scrollBar);
        frame.setVisible(true);
    }
}

