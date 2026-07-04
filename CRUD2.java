
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import log.Singletonlog;


public class CRUD2 {
    
    public void insertData(String Name, int Age, String Dept) throws SQLException {
        String qry = "insert into Students(stud_name, age, dept) values(?,?,?)";
        try(Connection connection = SingletonDB.getInstance().getConnection();
            PreparedStatement pt = connection.prepareStatement(qry)) {
             pt.setString(1, Name);
             pt.setInt(2,Age);
             pt.setString(3, Dept);
             int rowsAffected = pt.executeUpdate();
             //System.out.println(rowsAffected + "Rows Inserted.");
             Singletonlog.INSTANCE.loginfo("Insert operation success");
             Singletonlog.INSTANCE.loginfo(rowsAffected + "Rows Inserted.");


        } catch (SQLException e) {
                e.printStackTrace();
                Singletonlog.INSTANCE.logError("Insert operation failed");
                Singletonlog.INSTANCE.logError(e.getMessage());
        }
    }

    public void readData() throws SQLException {
         String qry = "select * from students";
         try (Connection connection = SingletonDB.getInstance().getConnection();
         Statement pt = connection.createStatement();
            ResultSet rs = pt.executeQuery(qry)) {

                Singletonlog.INSTANCE.loginfo("User Records");
                
                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("stud_id") + ", Name: " + rs.getString("stud_name") + ", Age: " + rs.getInt("age") + ", Department:" + rs.getString("dept"));
                    Singletonlog.INSTANCE.loginfo("ID: " + rs.getInt("stud_id") + ", Name: " + rs.getString("stud_name") + ", Age: " + rs.getInt("age") + ", Department:" + rs.getString("dept"));
                }

            } catch (SQLException e) {
                e.printStackTrace();
                    Singletonlog.INSTANCE.logError(e.getMessage());
            }   
    }

    public void updateData(int id, String Name) {
        String sql = "UPDATE Students SET stud_name = ? WHERE stud_id = ?";
        try (Connection connection = SingletonDB.getInstance().getConnection();
         PreparedStatement pt = connection.prepareStatement(sql)) {
         pt.setString(1, Name);
         pt.setInt(2, id);
        int rowsAffected = pt.executeUpdate();
        // System.out.println(rowsAffected + " Rows Updated.");

            Singletonlog.INSTANCE.loginfo("Updated Successfully");
            Singletonlog.INSTANCE.loginfo(rowsAffected + " Rows Updated.");

        } catch (SQLException e) {
            e.printStackTrace();
            Singletonlog.INSTANCE.logError(e.getMessage());
        }
    }

    public void deleteData(int id) {
        String sql = "delete from Students where stud_id=?";
        try (Connection connection = SingletonDB.getInstance().getConnection();
         PreparedStatement pt = connection.prepareStatement(sql)) {
            pt.setInt(1,id);
        int rowsAffected = pt.executeUpdate();
        // System.out.println(rowsAffected + " row(s) deleted.");
            Singletonlog.INSTANCE.loginfo("Delted successfully");
            Singletonlog.INSTANCE.loginfo(rowsAffected + "rows deleted");

        } catch (SQLException e) {
            e.printStackTrace();
            Singletonlog.INSTANCE.logError(e.getMessage());
        }
    }
}   

