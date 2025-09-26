public class TestConnection {
    public static void main(String[] args) {
        System.out.println("Testing Database Connection");
        
        try {
            System.out.println("1. Testing JDBC Driver loading...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("   ✓ MySQL JDBC Driver loaded successfully!");
            System.out.println("\n2. Testing database connection...");
            if (DBConnection.testConnection()) {
                System.out.println("   ✓ Database connection successful!");
                System.out.println("\nAll tests passed! Your setup is working correctly.");
            } else {
                System.out.println("   ✗ Database connection failed!");
            }
            
        } catch (ClassNotFoundException e) {
            System.err.println("   ✗ MySQL JDBC Driver not found!");
            System.err.println("   Make sure mysql-connector-j-9.4.0.jar is in the classpath");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("   ✗ Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

