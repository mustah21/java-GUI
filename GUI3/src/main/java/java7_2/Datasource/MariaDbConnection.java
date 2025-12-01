package java7_2.Datasource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class MariaDbConnection {

    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(
                        "jdbc:mariadb://localhost:3306/currency?user=appuser&password=password");
            } catch (SQLException e) {
                System.out.println("Connection failed: " + e);
            }
        }
        return connection;
    }

    public static void terminate() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e);
            }
        }
    }
}
