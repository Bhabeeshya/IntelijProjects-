package Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class PostgressConnectionTest {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/SchoolManagementSystem";
        String user = "postgres";
        String password = "root";

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to SchoolManagementSystem successfully!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
