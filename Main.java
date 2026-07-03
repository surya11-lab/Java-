import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) {
    try {
        // Load MySql Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish connection
        Connection connection = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/sakila?serverTimezone=UTC", "root", "root123"
        );

            // Create Statement
            Statement myStatement = connection.createStatement();

            //Execute SQL

            ResultSet resultSet = myStatement.executeQuery("Select * from actor limit 10");


            while (resultSet.next()) {
                int actorId = resultSet.getInt("actor_id");
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name"); 
                System.out.println("ActorID:"+actorId+",FName:"+firstName+",LName:"+lastName);
            }
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}