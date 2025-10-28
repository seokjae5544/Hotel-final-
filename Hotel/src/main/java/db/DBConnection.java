package db;
import java.sql.*;

public class DBConnection {
    private static Connection conn = null;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel?serverTimezone=Asia/Seoul",
                    "root",
                    "1111" // DB 비밀번호
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
