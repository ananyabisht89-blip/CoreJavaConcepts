// JDBC Example
// Name: Ananya Bisht

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        try {
            // Load the MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to your database
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bca_db",  // database name: bca_db
                    "root",                                // your MySQL username
                    "password"                             // your MySQL password
            );

            // Prepare SQL Insert statement
            String sql = "INSERT INTO students (name, rollNo) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "Ananya Bisht");
            ps.setInt(2, 9);

            // Execute the insert
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Connection successful and record inserted by Ananya Bisht!");

            // Close connection
            con.close();
        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }
}