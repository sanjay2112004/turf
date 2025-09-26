
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/turfBookingsystem?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "sanjay159";
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            System.out.println("MySQL JDBC Driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: MySQL JDBC Driver not found!");
            System.err.println("Make sure mysql-connector-j-x.x.x.jar is in the classpath");
            e.printStackTrace();
        }
    }
    public static Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            if (conn != null) {
                System.out.println("Database connected successfully!");
            }
            return conn;
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            throw e;
        }
    }

    public static boolean testConnection() {
        try (Connection conn = getConnection()) { 
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Test connection failed: " + e.getMessage());
            return false;
        }
    }
    public static void main(String[] args) {
        System.out.println("Connection test: " + (testConnection() ? "SUCCESS" : "FAILED"));
    }
}
