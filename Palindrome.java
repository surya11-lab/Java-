public class Palindrome {
    public static void main(String[] args) {

        String word = "tenet"; 
        String rev ="";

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
    

