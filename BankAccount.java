import java.lang.Exception;
import java.util.Scanner;

class InsufficientFundException extends Exception {
    public double amount;

    InsufficientFundException(double amt) {
        amount=amt;
    }

    public double getAmount() {
        return amount; 
    }

}

class Bank {
    private double balance;

    public double deposit(double amt) {
        balance+=amt;
        return balance;
    }

    public double withdraw(double amt) throws InsufficientFundException {
        if(amt <=balance) {
            balance-=amt;
            return balance;
        }
        else {
            double needs = amt - balance;
            throw new InsufficientFundException(needs);
        }
    }


}

public class BankAccount {
    public static void main(String[] args) {
        
        Scanner myScanner = new Scanner(System.in);
        int choice=10;
        Bank b = new Bank();
        double balance;
        while (choice!=0) {
            System.out.println("Enter your choice");
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("0.Exit");
            choice = myScanner.nextInt();
            if(choice==1) {
                System.out.println("Enter amount to deposit");
                double amount = myScanner.nextDouble();
                balance = b.deposit(amount);
                System.out.println("Balance:"+ balance);
            } else if(choice==2){
                System.out.println("Enter amount to withdraw");
                double amount = myScanner.nextDouble();
                try {
                    balance = b.withdraw(amount);
                    System.out.println("Balance:"+balance);
                } catch(InsufficientFundException e) {
                    System.out.println("Insufficent Balance, You are short "+ e.getAmount());
                    e.printStackTrace();
                }
            } else {
                System.out.println("Enter correct choice");
            }
        }
        

        myScanner.close();

    }
}
