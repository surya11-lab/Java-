import java.util.ArrayList;
import java.util.List;


public class Arraylist {
    public static void main(String[] args) {

        List <String> array = new ArrayList<>();
        array.add("Grapes");
        array.add("Mangoo");
        array.add("Apple");
        array.add("Orange");

 
        for(String Fruit:array) {
            System.out.println(Fruit);
        }
        
    }

    
}
