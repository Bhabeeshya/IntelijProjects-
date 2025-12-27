import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;

public class Lab2k extends JFrame {

    public Lab2k() {
        // Set up the frame
        setTitle("JPasswordField Demo");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Label
        JLabel label = new JLabel("Enter password: ");
        add(label);

        // Password field
        JPasswordField pf = new JPasswordField(15);
        add(pf);

        // Button to submit
        JButton submitButton = new JButton("Submit");
        add(submitButton);

        // Action listener for the button
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Get password
                char[] pwd = pf.getPassword();

                // Print password (for demo only)
                System.out.println("Password entered: " + new String(pwd));

                // Clear the password array for security
                Arrays.fill(pwd, '\0');

                // Optional: clear the field after reading
                pf.setText("");
            }
        });

        // Make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        // Run the GUI in the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new Lab2k());
    }
}

