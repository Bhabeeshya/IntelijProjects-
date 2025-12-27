package SMS.Controller;

import SMS.Student_Model.Student;
import SMS.Student_Model.StudentModel;
import SMS.View.StudentForm;

import javax.swing.*;

public class StudentController {

    private StudentForm studentForm;
    private StudentModel model;

    public StudentController(StudentForm studentForm, StudentModel studentModel) {
        this.studentForm = studentForm;
        this.model = studentModel;
        studentForm.btnAdd.addActionListener(e -> {
            createStudent();
        });

    }

    public void createStudent() {
        // read values from form using getters
        String id = studentForm.txtID.getText();
        String name = studentForm.txtName.getText();
        String email = studentForm.txtEmail.getText();
//        String gender = studentForm.txtGender.getText();
        String gender = "Male";
        String dept = "IT";
        String courses = "BCA";
        String address = studentForm.txtAddress.getText();

        // create student object
        Student s = new Student();
        s.setId(Integer.parseInt(id));
        s.setName(name);
        s.setEmail(email);
        s.setGender(gender);
        s.setDepartment(dept);
        s.setCourses(courses);
        s.setAddress(address);


        // insert into database
        boolean success = model.insertStudent(s);

        if (success) {
            JOptionPane.showMessageDialog(null, "Student added successfully!");

            // update table
            studentForm.model.addRow(new Object[]{
                    s.getId(), s.getName(), s.getEmail(), s.getGender(),
                    s.getDepartment(), s.getCourses(), s.getAddress()
            });

            // clear form
            studentForm.clearForm();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to add student.");
        }
    }
}
