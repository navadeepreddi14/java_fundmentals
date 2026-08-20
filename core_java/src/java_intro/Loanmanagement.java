package java_intro;

public class Loanmanagement {

    String customer_name;
    double loanamount;
    int interest_rate;
    int loantenure;

    public Loanmanagement(String customer_name, double loanamount, int interest_rate, int loantenure) {
        this.customer_name = customer_name;
        this.loanamount = loanamount;
        this.interest_rate = interest_rate;
        this.loantenure = loantenure;
    }

    double calculateInterest() {
        double interest = loanamount * interest_rate * loantenure / 100;
        
        return interest;
    }

    double calculateTotalAmount(double interest) {
        return loanamount + interest;
    }

    double calculateMonthlyEMI(double totalAmount) {
        return totalAmount / (loantenure * 12);
    }

    void displayLoanSummary(double interest, double totalAmount, double emi) {
        System.out.println("Customer Name   : " + customer_name);
        System.out.println("Loan Amount     : " + loanamount);
        System.out.println("Interest Rate   : " + interest_rate + "%");
        System.out.println("Loan Tenure     : " + loantenure + " years");
        System.out.println("Interest        : " + interest);
        System.out.println("Total Amount    : " + totalAmount);
        System.out.println("Monthly EMI     : " + emi);
        System.out.println("--------------------------------");
    }

    public static void main(String[] args) {

        Loanmanagement loan1 = new Loanmanagement("Navadeep", 500000, 8, 5);

        double interest1 = loan1.calculateInterest();
        double totalAmount1 = loan1.calculateTotalAmount(interest1);
        double emi1 = loan1.calculateMonthlyEMI(totalAmount1);

        loan1.displayLoanSummary(interest1, totalAmount1, emi1);

        Loanmanagement loan2 = new Loanmanagement("Rahul", 300000, 7, 3);

        double interest2 = loan2.calculateInterest();
        double totalAmount2 = loan2.calculateTotalAmount(interest2);
        double emi2 = loan2.calculateMonthlyEMI(totalAmount2);

        loan2.displayLoanSummary(interest2, totalAmount2, emi2);
    }
}