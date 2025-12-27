import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class TextEvent {
    public static void main(String[] args) {

        JFrame frame = new JFrame("TextEvent ");
        frame.setSize(300, 300);
        frame.setLayout(null);


        JTextField textField = new JTextField();
        textField.setBounds(50, 100, 200, 40);


        textField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                showMessage();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                showMessage();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                showMessage();
            }

            private void showMessage() {
                JOptionPane.showMessageDialog(frame, "Text Changed: " + textField.getText());
            }
        });

        frame.add(textField);
        frame.setVisible(true);
    }
}

