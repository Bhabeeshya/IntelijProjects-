package Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCDelete {
    public static void main(String[] args) {
//        String url="jdbc:postgresql://localhost:5432/SchoolManagementSystem";
//        String user="postgres";
//        String password="root";
//        try{
//            Class.forName("org.postgresql.Driver");
//            Connection conn= DriverManager.getConnection(url,user,password);
//            System.out.println("Connected to postgres Successfully");
//
//            String query="Delete FROM students where  id=3";
//            PreparedStatement ps=conn.prepareStatement(query);
//            ps.executeUpdate();
//            System.out.println("Data inserted successfully");
//        }catch(SQLException | ClassNotFoundException e){
//            e.printStackTrace();
//        }
//    }
//}
        String url = "jdbc:postgresql://localhost:5432/SchoolManagementSystem";
        String user = "postgres";
        String password = "root";

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected!");

            // DELETE query
            String deleteQuery = "DELETE FROM students WHERE id =?";
            PreparedStatement ps = conn.prepareStatement(deleteQuery);
            ps.setInt(1, 1); // change ID as needed

            int rows = ps.executeUpdate();
            System.out.println(rows + " row(s) deleted!");

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}