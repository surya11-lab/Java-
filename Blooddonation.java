import java.util.Scanner;

public class Blooddonation {
    public static void main(String[] args) {
        
        Scanner donation= new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = donation.nextInt();
        donation.close();

        Scanner donation1 = new Scanner(System.in);
        System.out.println("Enter your weight:");
        int weight= donation1.nextInt();
        donation1.close();

        if(age>20) {
            if(weight>=55){
                System.out.println("You are eligible for blood donation");
            }else{
                System.out.println("You are not eligible for blood donation");

            }
            
        } else {
            System.out.println("You are not eligible for blood donation");
        }
    }
}
    
    

