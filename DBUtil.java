import java.sql.*;

public class DBUtil {
    public static Connection getConnection() throws Exception {
        Class.forName("org.sqlite.JDBC");
        return DriverManager.getConnection("jdbc:sqlite:passport.db");
    }
}
