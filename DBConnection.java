import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Apna database name check kar lena (meeting_db)
            String url = "jdbc:mysql://localhost:3306/meeting_db";
            String user = "root";        // Tera MySQL username
            String password = "8955"; // Yahan apna actual MySQL password daal

            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}
