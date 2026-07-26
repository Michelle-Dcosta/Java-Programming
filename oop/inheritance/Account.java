package oop.inheritance;

public class Account {
    String name;
    int accNo;
    double balance;

    public Account(String name, int accNo, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
    }

    public void accountDetails() {
        System.out.println("Name:" + name);
        System.out.println("AccNo:" + accNo);
        System.out.println("Balance:" + balance);
        System.out.println("_______________");
    }

    public void withdrawal(int amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Transaction Successful");
            System.out.println("Balance:" + balance);
        } else {
            System.out.println("Insufficient Balance");
            System.out.println("Balance:" + balance);
        }
    }

    public void deposit(int amount) {
        balance += amount;
        System.out.println("Transaction Successful");
        System.out.println("Balance:" + balance);
    }

    public static void main(String[] args) {
        Account a = new Account("Virat", 18, 2025);
        a.accountDetails();
        a.withdrawal(400);
        a.deposit(500);
    }
}
