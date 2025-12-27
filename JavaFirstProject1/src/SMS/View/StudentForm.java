package SMS.View;
import SMS.Student_Model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentForm extends JFrame  {

    // Form components
    public JTextField txtID, txtName, txtEmail;
    public JTextArea txtAddress;
    public JTextField txtDepartment;
    public JTextField txtCourses;
    public JTextField txtGender;
    public JRadioButton rbMale, rbFemale;
    public JCheckBox cbJava, cbDotNet, cbMobile;
    public JComboBox<String> cbDepartment;
    public JButton btnAdd, btnClear, btnExit;
    public JTable table;
    public DefaultTableModel model;

    public StudentForm() {
        setTitle("Student Management System");
        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setVisible(true);

        // ----------- Form Panel -----------
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));
        formPanel.setBackground(new Color(230, 240, 250)); // light blue background

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // ID
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblID = new JLabel("Student ID:");
        lblID.setForeground(new Color(0, 70, 140));
        formPanel.add(lblID, gbc);
        gbc.gridx = 1;
        txtID = new JTextField(15);
        txtID.setBackground(new Color(255, 255, 230));
        formPanel.add(txtID, gbc);

        // Name
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblName = new JLabel("Name:");
        lblName.setForeground(new Color(0, 70, 140));
        formPanel.add(lblName, gbc);
        gbc.gridx = 1;
        txtName = new JTextField(15);
        txtName.setBackground(new Color(255, 255, 230));
        formPanel.add(txtName, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(new Color(0, 70, 140));
        formPanel.add(lblEmail, gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(15);
        txtEmail.setBackground(new Color(255, 255, 230));
        formPanel.add(txtEmail, gbc);

        // Gender
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel lblGender = new JLabel("Gender:");
        lblGender.setForeground(new Color(0, 70, 140));
        formPanel.add(lblGender, gbc);
        gbc.gridx = 1;
        rbMale = new JRadioButton("Male");
        rbMale.setBackground(new Color(230, 240, 250));
        rbFemale = new JRadioButton("Female");
        rbFemale.setBackground(new Color(230, 240, 250));
        ButtonGroup bgGender = new ButtonGroup();
        bgGender.add(rbMale); bgGender.add(rbFemale);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        genderPanel.setBackground(new Color(230, 240, 250));
        genderPanel.add(rbMale); genderPanel.add(rbFemale);
        formPanel.add(genderPanel, gbc);

        // Department
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel lblDept = new JLabel("Department:");
        lblDept.setForeground(new Color(0, 70, 140));
        formPanel.add(lblDept, gbc);
        gbc.gridx = 1;
        cbDepartment = new JComboBox<>(new String[]{"Select", "IT", "Finance", "BCA", "Marketing"});
        cbDepartment.setBackground(new Color(255, 255, 230));
        formPanel.add(cbDepartment, gbc);

        // Courses
        gbc.gridx = 0; gbc.gridy = 5;
        JLabel lblCourse = new JLabel("Courses:");
        lblCourse.setForeground(new Color(0, 70, 140));
        formPanel.add(lblCourse, gbc);
        gbc.gridx = 1;
        cbJava = new JCheckBox("Advance Java"); cbJava.setBackground(new Color(230, 240, 250));
        cbDotNet = new JCheckBox(".Net"); cbDotNet.setBackground(new Color(230, 240, 250));
        cbMobile = new JCheckBox("Mobile Programming"); cbMobile.setBackground(new Color(230, 240, 250));
        JPanel coursePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        coursePanel.setBackground(new Color(230, 240, 250));
        coursePanel.add(cbJava); coursePanel.add(cbDotNet); coursePanel.add(cbMobile);
        formPanel.add(coursePanel, gbc);

        // Address
        gbc.gridx = 0; gbc.gridy = 6;
        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setForeground(new Color(0, 70, 150));
        formPanel.add(lblAddress, gbc);
        gbc.gridx = 1;
        txtAddress = new JTextArea(3, 15);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        txtAddress.setBackground(new Color(255, 255, 230));
        formPanel.add(new JScrollPane(txtAddress), gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(200, 220, 240));
        btnAdd = new JButton("Add"); btnAdd.setBackground(new Color(100, 180, 240)); btnAdd.setForeground(Color.white);
        btnClear = new JButton("Clear"); btnClear.setBackground(new Color(240, 100, 100)); btnClear.setForeground(Color.white);
        btnExit = new JButton("Exit"); btnExit.setBackground(new Color(120, 120, 120)); btnExit.setForeground(Color.white);
        buttonPanel.add(btnAdd); buttonPanel.add(btnClear); buttonPanel.add(btnExit);
        formPanel.add(buttonPanel, gbc);

        add(formPanel, BorderLayout.NORTH);
        model = new DefaultTableModel(new String[]{"ID", "Name", "Email", "Gender", "Department", "Courses", "Address"}, 0);
        table = new JTable(model);
        table.setBackground(new Color(245, 245, 255));
        table.setFillsViewportHeight(true);
        JScrollPane tableScroll = new JScrollPane(table);
        add(tableScroll, BorderLayout.CENTER);

        // ----------- Button Actions -----------
//        btnAdd.addActionListener(e -> addStudent());
        btnClear.addActionListener(e -> clearForm());
        btnExit.addActionListener(e -> System.exit(0));
    }

    private void addStudent() {
        String id = txtID.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "";
        String department = cbDepartment.getSelectedItem().toString();

        StringBuilder courses = new StringBuilder();
        if (cbJava.isSelected()) courses.append("Advance Java ");
        if (cbDotNet.isSelected()) courses.append(".Net ");
        if (cbMobile.isSelected()) courses.append("Mobile Programming ");

        String address = txtAddress.getText().trim();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || gender.isEmpty() ||
                department.equals("Select") || courses.toString().isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields properly.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        model.addRow(new Object[]{id, name, email, gender, department, courses.toString(), address});
        JOptionPane.showMessageDialog(this, "Student added successfully!");
        clearForm();
    }

    public void clearForm() {
        txtID.setText("");
        txtName.setText("");
        txtEmail.setText("");
        rbMale.setSelected(false);
        rbFemale.setSelected(false);
        cbDepartment.setSelectedIndex(0);
        cbJava.setSelected(false);
        cbDotNet.setSelected(false);
        cbMobile.setSelected(false);
        txtAddress.setText("");
    }

}
