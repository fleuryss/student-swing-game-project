import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    // Sesuaikan URL dengan nama database 'game_project' dan port 3308 Anda
    private static final String URL = "jdbc:mysql://localhost:3308/game_project";
    private static final String USER = "root";
    private static final String PASSWORD = "Bentot!@21";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver tidak ditemukan: " + e.getMessage());
        }
    }
}