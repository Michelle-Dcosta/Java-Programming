import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int password = 1234;
        double balance = 1200;

        System.out.println("Enter the pin:");
        int pwd = s.nextInt();

        if (pwd == password) {
            System.out.println("Enter 1 for withdrawal / 2 for deposit:");
            int option = s.nextInt();
            switch (option) {
                case 1: {
                    System.out.println("Enter the withdrawal amount:");
                    int bal = s.nextInt();
                    if (bal <= balance) {
                        balance = balance - bal;
                        System.out.println("Transaction Successful");
                        System.out.println("Balance:" + balance);
                    } else {
                        System.out.println("Insufficient Balance");
                        System.out.println("Balance:" + balance);
                    }
                    break;
                }
                case 2: {
                    System.out.println("Enter the amount to deposit:");
                    int dep = s.nextInt();
                    balance += dep;
                    System.out.println("Transaction Successful");
                    System.out.println("Balance:" + balance);
                    break;
                }
                default:
                    System.out.println("Invalid option");
            }
        } else {
            System.out.println("Invalid pin");
        }
        System.out.println("Thank you for using");
        s.close();
    }
}
