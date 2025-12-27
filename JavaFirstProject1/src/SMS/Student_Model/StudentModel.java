package SMS.Student_Model;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static java.sql.DriverManager.getConnection;

public class StudentModel {
    public Connection getConnection() throws ClassNotFoundException, SQLException {

        String url = "jdbc:postgresql://localhost:5432/SchoolManagementSystem";
        String user = "postgres";
        String password = "root";

        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(url, user, password);
    }

    public boolean insertStudent(Student student) {
        String query = "Insert into students(id,name,email,gender,department,courses,address) values (?,?,?,?,?,?,?)";
        try {
            Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getGender());
            ps.setString(5, student.getDepartment());
            ps.setString(6, student.getCourses());
            ps.setString(7, student.getAddress());

            ps.executeUpdate();
            System.out.println("Successfully inserted into students");


        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public List<Student> getAllStudent() {
        List<Student> list = new ArrayList<>();
        try {
            String sql = "Select * from students";
            Statement st = getConnection().createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setGender(rs.getString("gender"));
                s.setDepartment(rs.getString("department"));
                s.setCourses(rs.getString("course"));
                s.setAddress(rs.getString("address"));
                list.add(s);
            }

            getConnection().close();
        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }

public boolean DeleteStudent(int id) {
    String deleteQuery = "Delete from students where id=?";
    try {
        Connection connection = getConnection();
        PreparedStatement ps = connection.prepareStatement(deleteQuery);
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Successfully deleted students");
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
    return true;
}

public boolean UpdateStudent(Student std) {
    String updateQuery = "UPDATE students SET name=?,email=?,gender=?,department=?,courses=?,address=? WHERE id=?";
    try {
        Connection connection = getConnection();
        PreparedStatement ps = connection.prepareStatement(updateQuery);
        ps.setInt(1, std.getId());
        ps.setString(2, std.getName());
        ps.setString(3, std.getEmail());
        ps.setString(4, std.getGender());
        ps.setString(5, std.getDepartment());
        ps.setString(6, std.getCourses());
        ps.setString(7, std.getAddress());
        ps.executeUpdate();
        System.out.println("Successfully updated students");
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
    return true;

}
}






