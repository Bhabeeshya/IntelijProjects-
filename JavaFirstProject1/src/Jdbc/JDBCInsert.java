package Jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCInsert {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/SchoolManagementSystem";
        String user = "postgres";
        String password = "root";

        int id=4;
        String name="Bhabishya";
        String email="bhabishya123@gmail.com";
        String gender="female";
        String department="IT";
        String course="java";
        String address="Balaju";

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to PostgreSQL successfully!");
            String query="INSERT INTO students(id,name,email,gender,department,courses,address) VALUES(?,?,?,?,?,?,?)";
            PreparedStatement ps=conn.prepareStatement(query);
            ps.setInt(1,id);
            ps.setString(3,email);
            ps.setString(2,name);
            ps.setString(4,gender);
            ps.setString(5,department);
            ps.setString(6,course);
            ps.setString(7,address);
            ps.execute();
            System.out.println("Data inserted successfully!!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
