import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;


public class SingletonDB {
    private static final String URL = ("jdbc:mysql://localhost:3306/singletonclass?serverTimezone=UTC");
    private static final String USER = "root";
    private static final String PASSWORD = "root123";   

    private Connection con;
    
    private SingletonDB() {
        try{
            this.con = DriverManager.getConnection(URL,USER,PASSWORD);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static class SingletonHelper {
        private static final SingletonDB INSTANCE = new SingletonDB();
    }

    public static SingletonDB getInstance() {
        return SingletonHelper.INSTANCE;
    }
    public Connection getConnection() {
        return con;
    }

    public void closeConnection() {
        if(con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}   




