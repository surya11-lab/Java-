import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int num = sc.nextInt();
        sc.close();

        int originalNum = num; // Store the original number for comparison
        int reverseNum = 0, remainder;

        while (num != 0) {
            remainder = num % 10;           // Extract the last digit
            reverseNum = (reverseNum * 10) + remainder; // Build the reversed number
            num = num / 10;                 // Remove the last digit
        }

        if (originalNum == reverseNum) {
            System.out.println("Yes, the given number " + originalNum + " is a palindrome.");
        } else {
            System.out.println("No, the given number " + originalNum + " is not a palindrome.");
        }
    }
}
