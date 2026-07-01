import java.util.Scanner;
public class Palindrome1 {
    public static void main(String[] args) {

        Scanner myscanner = new Scanner(System.in);
        System.out.println("Enter the word:");
        String word=myscanner.nextLine();
        myscanner.close();

        String rev="";
        
        for(int i=word.length()-1; i>=0; i--) {
            rev = rev + word.charAt(i);
        }

        if(word.equals(rev)) {
            System.out.println(rev+"This word is a palindrome");
        }else{
            System.out.println(rev+"This is not a palindrome");
        }

    }
    
}
