package factory;
import java.sql.*;

public class DBConn {
    static Connection con;
    public static Connection getConn() {
        try {
            if(con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/todolist", // your DB name
                    "root", // your username
                    "" // your password
                );
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}