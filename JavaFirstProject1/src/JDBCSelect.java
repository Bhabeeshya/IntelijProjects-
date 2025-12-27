import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JDBCSelect {
    public static void main(String[]args){
        String url = "jdbc:postgresql://localhost:5432/SchoolManagementSystem";
        String user = "postgres";
        String password = "root";

        try{
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url,user,password);
            System.out.println("Data connected succesfully");
            String query = "select * from students";
            PreparedStatement ps=conn.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println(rs.getString("id"));
                System.out.println(rs.getString("Name"));
                System.out.println(rs.getString("Email"));
                System.out.println(rs.getString("Gender"));
                System.out.println(rs.getString("Department"));
                System.out.println(rs.getString("Courses"));
                System.out.println(rs.getString("Address"));
            }

            ps.execute();
            System.out.println("Data inserted successfully!!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
