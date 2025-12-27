package Jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCUpdate {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/SchoolManagementSystem";
        String user = "postgres";
        String password = "root";

        int id = 11;
        String name = "Bhabishya";
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to postgres Successfully");

            String query = "Update students SET name=" +
                    " where id=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2,id);
            int rowsCount = ps.executeUpdate();
            System.out.println(rowsCount);
            System.out.println("Data inserted successfully");
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
