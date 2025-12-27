import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class JavaForm extends JFrame {

    private JTextField txtID, txtName, txtEmail;
    private JTextArea txtAddress;
    private JRadioButton rbMale, rbFemale;
    private JCheckBox cbJava, cbDotNet, cbMobile;
    private JComboBox<String> cbDepartment;
    private JButton btnAdd, btnClear;
    private JTable table;
    private DefaultTableModel model;

    public JavaForm() {
        setTitle("Student Management System");
        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ----------- Menu Bar -----------
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // Edit Menu
        JMenu editMenu = new JMenu("Edit");
        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Student Management System v1.0\nDeveloped in Java Swing", "About", JOptionPane.INFORMATION_MESSAGE)
        );
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        // ----------- Form Panel -----------
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));
        formPanel.setBackground(new Color(230, 240, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // ID
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1;
        txtID = new JTextField(15); txtID.setBackground(new Color(255,255,230));
        formPanel.add(txtID, gbc);

        // Name
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField(15); txtName.setBackground(new Color(255,255,230));
        formPanel.add(txtName, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(15); txtEmail.setBackground(new Color(255,255,230));
        formPanel.add(txtEmail, gbc);

        // Gender
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1;
        rbMale = new JRadioButton("Male"); rbMale.setBackground(new Color(230,240,250));
        rbFemale = new JRadioButton("Female"); rbFemale.setBackground(new Color(230,240,250));
        ButtonGroup bgGender = new ButtonGroup(); bgGender.add(rbMale); bgGender.add(rbFemale);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10,0)); genderPanel.setBackground(new Color(230,240,250));
        genderPanel.add(rbMale); genderPanel.add(rbFemale);
        formPanel.add(genderPanel, gbc);

        // Department
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Department:"), gbc);
        gbc.gridx = 1;
        cbDepartment = new JComboBox<>(new String[]{"Select", "IT", "Finance", "BCA", "Marketing"});
        cbDepartment.setBackground(new Color(255,255,230));
        formPanel.add(cbDepartment, gbc);

        // Courses
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Courses:"), gbc);
        gbc.gridx = 1;
        cbJava = new JCheckBox("Advance Java"); cbJava.setBackground(new Color(230,240,250));
        cbDotNet = new JCheckBox(".Net"); cbDotNet.setBackground(new Color(230,240,250));
        cbMobile = new JCheckBox("Mobile Programming"); cbMobile.setBackground(new Color(230,240,250));
        JPanel coursePanel = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0)); coursePanel.setBackground(new Color(230,240,250));
        coursePanel.add(cbJava); coursePanel.add(cbDotNet); coursePanel.add(cbMobile);
        formPanel.add(coursePanel, gbc);

        // Address
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        txtAddress = new JTextArea(3,15); txtAddress.setLineWrap(true); txtAddress.setWrapStyleWord(true); txtAddress.setBackground(new Color(255,255,230));
        formPanel.add(new JScrollPane(txtAddress), gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(200,220,240));
        btnAdd = new JButton("Add"); btnClear = new JButton("Clear");
        btnAdd.setBackground(new Color(100,180,240)); btnAdd.setForeground(Color.white);
        btnClear.setBackground(new Color(240,100,100)); btnClear.setForeground(Color.white);
        buttonPanel.add(btnAdd); buttonPanel.add(btnClear);
        formPanel.add(buttonPanel, gbc);

        add(formPanel, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel(new String[]{"ID","Name","Email","Gender","Department","Courses","Address"},0);
        table = new JTable(model); table.setBackground(new Color(245,245,255)); table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Button Actions
        btnAdd.addActionListener(e -> addStudent());
        btnClear.addActionListener(e -> clearForm());
    }

    private void addStudent() {
        String id = txtID.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "";
        String department = cbDepartment.getSelectedItem().toString();

        StringBuilder courses = new StringBuilder();
        if(cbJava.isSelected()) courses.append("Advance Java ");
        if(cbDotNet.isSelected()) courses.append(".Net ");
        if(cbMobile.isSelected()) courses.append("Mobile Programming ");

        String address = txtAddress.getText().trim();

        if(id.isEmpty() || name.isEmpty() || email.isEmpty() || gender.isEmpty() || department.equals("Select") || courses.toString().isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Please fill all fields properly.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        model.addRow(new Object[]{id,name,email,gender,department,courses.toString(),address});
        JOptionPane.showMessageDialog(this,"Student added successfully!");
        clearForm();
    }

    private void clearForm() {
        txtID.setText(""); txtName.setText(""); txtEmail.setText(""); rbMale.setSelected(false); rbFemale.setSelected(false);
        cbDepartment.setSelectedIndex(0); cbJava.setSelected(false); cbDotNet.setSelected(false); cbMobile.setSelected(false);
        txtAddress.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JavaForm().setVisible(true));
    }
}
