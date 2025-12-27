package SMS;

import SMS.Controller.StudentController;
import SMS.Student_Model.StudentModel;
import SMS.View.StudentForm;

public class SmsApp {
    public static void main(String[] args) {
        new StudentController(new StudentForm(), new StudentModel());
    }
}
