package es.angeldam.model.connection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class MySQLConnection {
    private static Connection conn = null;
    private static final String URL = "jdbc:mysql://localhost:3307/colegio";
    private static final String USER = "root";
    private static final String PASSWORD = "root";
    private MySQLConnection() {
    }
    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            conn = null;
        }
        return conn;
    }
    public static void close() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            } finally {
                conn = null;
            }
        }
    }
}
