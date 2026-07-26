package oop.inheritance;

// Multilevel inheritance: HomeLoan -> LoanAccount -> Account
public class HomeLoan extends LoanAccount {
    int emi;

    HomeLoan(int emi) {
        super(500);
        this.emi = emi;
    }

    public void homeLoanDetails() {
        System.out.println("Monthly EMI:" + emi);
        System.out.println("_______________");
    }

    public static void main(String[] args) {
        HomeLoan h = new HomeLoan(500);
        h.accountDetails();
        h.loanAccountDetails();
        h.homeLoanDetails();
    }
}
