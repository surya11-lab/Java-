import java.util.Map;
import java.util.HashMap;


public class Hashmapex {
    public static void main(String[] args) {

        Map <Integer, String> mapex = new HashMap<> ();
        mapex.put(001, "leo");
        mapex.put(002,"Pitt");
        mapex.put(003,"Jake");
        mapex.put(004, "Surya");

        for(Map.Entry<Integer, String> entry : mapex.entrySet()){
            System.out.println(" Reg_no: " + entry.getKey()+" Std_name " + entry.getValue());
        }
        mapex.remove(004);
            System.out.println(mapex);

    
    }
}
