import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_db",
                    "root",
                    "Nishant.@122"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
