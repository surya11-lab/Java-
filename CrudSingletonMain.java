import java.util.Scanner;
import java.sql.SQLException;


public class CrudSingletonMain {

    public static void main(String[] args) {
        try {
            Scanner in = new Scanner(System.in);
 
            while(true) {
                System.out.println("CRUD Operations");
                System.out.println("1: Insert");
                System.out.println("2: Update");
                System.out.println("3: Read");
                System.out.println("4: Delete");
                System.out.println("5: Exit");
                System.out.println("Enter a value:");
                int value = in.nextInt();
                
                CRUD2 crud2 = new CRUD2();

                switch(value) {
                    case 1:
                        crud2.insertData("Thiru", 18, "CSE");
                        break;
                    case 2:
                        crud2.updateData(1, "Surya");
                        break;
                    case 3:
                        crud2.readData();
                        break;    
                    case 4:
                        crud2.deleteData(1);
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