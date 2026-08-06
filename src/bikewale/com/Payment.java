package bikewale.com;

public class Payment {

    private String paymentMode;
    private double amount;
    private int emiMonths;
    private double downPayment;
    private double emiAmount;

    // Default Constructor
    public Payment() {

    }

    // Cash Payment
    public void cashPayment(double amount) {

        this.paymentMode = "Cash";
        this.amount = amount;
        this.downPayment = amount;
        this.emiMonths = 0;
        this.emiAmount = 0;

    }

    // Finance Payment
    public void financePayment(double amount, double downPayment, int emiMonths) {

        this.paymentMode = "Finance";
        this.amount = amount;
        this.downPayment = downPayment;
        this.emiMonths = emiMonths;

        double balance = amount - downPayment;
        this.emiAmount = balance / emiMonths;

    }

    // EMI Payment
    public void emiPayment(double amount, int emiMonths) {

        this.paymentMode = "EMI";
        this.amount = amount;
        this.downPayment = 0;
        this.emiMonths = emiMonths;

        this.emiAmount = amount / emiMonths;

    }

    // Getters
    public String getPaymentMode() {
        return paymentMode;
    }

    public double getAmount() {
        return amount;
    }

    public double getDownPayment() {
        return downPayment;
    }

    public int getEmiMonths() {
        return emiMonths;
    }

    public double getEmiAmount() {
        return emiAmount;
    }

    // Display Payment Details
    public void displayPaymentDetails() {

        System.out.println("\n========== PAYMENT DETAILS ==========");

        System.out.println("Payment Mode : " + paymentMode);
        System.out.println("Total Amount : ₹" + amount);

        if (paymentMode.equalsIgnoreCase("Finance")) {

            System.out.println("Down Payment : ₹" + downPayment);
            System.out.println("Finance Amount : ₹" + (amount - downPayment));
            System.out.println("EMI Months : " + emiMonths);
            System.out.println("Monthly EMI : ₹" + String.format("%.2f", emiAmount));

        } else if (paymentMode.equalsIgnoreCase("EMI")) {

            System.out.println("EMI Months : " + emiMonths);
            System.out.println("Monthly EMI : ₹" + String.format("%.2f", emiAmount));

        } else {

            System.out.println("Paid Successfully.");

        }

        System.out.println("=====================================");
    }

}