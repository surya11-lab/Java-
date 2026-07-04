import java.util.Scanner;
import users.User;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;


public class CRUD {

    private static final String URL = "jdbc:mysql://localhost:3306/Javademo?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            Scanner in = new Scanner(System.in);
            Scanner str = new Scanner(System.in);
 
            while(true) {
                System.out.println("CRUD Operations");
                System.out.println("1: Insert");
                System.out.println("2: Update");
                System.out.println("3: Read");
                System.out.println("4: Delete");
                System.out.println("5: Exit");
                System.out.println("Enter a value:");
                int value = in.nextInt();
                
                User user = new User();

                switch(value) {
                    case 1:
                        user.insertData(con,str,in);
                        break;
                    case 2:
                        user.updateData(con,str,in);
                        break;
                    case 3:
                        user.readData(con);
                        break;    
                    case 4:
                        user.deleteData(con, str, in);
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Enter a valid choice:");    
                }
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    
}