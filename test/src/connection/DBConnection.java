package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private final String user = "root";
    private final String password = "";
    private final String url = "jdbc:mysql://localhost:3306/shop?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private Connection con = null;

    public Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            // Display complete trace for debugging (missing driver, credentials, etc.)x
            System.err.println("Error getting connection: " + e.getMessage());
            e.printStackTrace();
        }
        return con;
    }
}
