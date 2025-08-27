package quiz.application;
import java.sql.*;

public class DatabaseConnection {
    static Connection conn;

    public static Connection getConnection() {
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the connection
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/quizdb", "root", "Admin");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
