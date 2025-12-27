import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCInsertDynamic {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/SchoolManagementSystem";
        String user = "postgres";
        String password = "root";

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to PostgreSQL successfully!");
            String query="INSERT INTO students(id,name,email,gender,department,courses,address)VALUES(10,'Ram','ram123@gmail.com','male','IT','java','kalanki')";
            PreparedStatement ps=conn.prepareStatement(query);
            ps.execute();
            System.out.println("Data inserted successfully!!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

