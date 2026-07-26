package oop.inheritance;

public class LoanAccount extends Account {
    int loan;

    LoanAccount(int loan) {
        super("Virat", 18, 2025);
        this.loan = loan;
    }

    public void loanAccountDetails() {
        System.out.println("Monthly Loan:" + loan);
        System.out.println("_______________");
    }

    public static void main(String[] args) {
        LoanAccount a = new LoanAccount(500);
        a.accountDetails();
        a.loanAccountDetails();
    }
}
