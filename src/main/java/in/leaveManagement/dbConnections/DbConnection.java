package in.leaveManagement.dbConnections;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

    public static Connection getConnection(){
        try {
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/leavemanagement",
                    "postgres", "123");

            return connection;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
