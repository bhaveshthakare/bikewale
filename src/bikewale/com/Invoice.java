package bikewale.com;

import java.time.LocalDate;
import java.time.LocalTime;

public class Invoice {

    public void printInvoice(Customer customer,
                             Payment payment,
                             String brand,
                             String bikeName,
                             String colour,
                             double exShowroom,
                             double onRoad) {

        System.out.println();
        System.out.println("=========================================================");
        System.out.println("                  BIKEWALE INVOICE");
        System.out.println("=========================================================");

        System.out.println("Invoice Date : " + LocalDate.now());
        System.out.println("Invoice Time : " + LocalTime.now().withNano(0));

        System.out.println("---------------------------------------------------------");

        System.out.println("CUSTOMER DETAILS");

        System.out.println("Customer Name : " + customer.getCustomerName());
        System.out.println("Mobile Number : " + customer.getMobileNumber());
        System.out.println("Email         : " + customer.getEmail());
        System.out.println("City          : " + customer.getCity());
        System.out.println("Address       : " + customer.getAddress());
        System.out.println("Pincode       : " + customer.getPincode());
        System.out.println("Aadhaar No.   : " + customer.getAadhaarNumber());

        System.out.println("---------------------------------------------------------");

        System.out.println("BIKE DETAILS");

        System.out.println("Brand         : " + brand);
        System.out.println("Bike Name     : " + bikeName);
        System.out.println("Colour        : " + colour);

        System.out.println("Ex-Showroom   : ₹" + exShowroom);
        System.out.println("On-Road Price : ₹" + onRoad);

        System.out.println("---------------------------------------------------------");

        System.out.println("PAYMENT DETAILS");

        System.out.println("Payment Mode  : " + payment.getPaymentMode());

        if (payment.getPaymentMode().equalsIgnoreCase("Finance")) {

            System.out.println("Down Payment  : ₹" + payment.getDownPayment());
            System.out.println("Finance Amount: ₹"
                    + (payment.getAmount() - payment.getDownPayment()));
            System.out.println("EMI Months    : " + payment.getEmiMonths());
            System.out.println("Monthly EMI   : ₹"
                    + String.format("%.2f", payment.getEmiAmount()));

        } else if (payment.getPaymentMode().equalsIgnoreCase("EMI")) {

            System.out.println("EMI Months    : " + payment.getEmiMonths());
            System.out.println("Monthly EMI   : ₹"
                    + String.format("%.2f", payment.getEmiAmount()));

        } else {

            System.out.println("Amount Paid   : ₹" + payment.getAmount());

        }

        System.out.println("---------------------------------------------------------");

        System.out.println("TOTAL AMOUNT  : ₹" + onRoad);

        System.out.println("=========================================================");
        System.out.println("Congratulations!");
        System.out.println("Your Bike Booking has been Confirmed.");
        System.out.println("Thank you for choosing BikeWale.");
        System.out.println("Ride Safe!");
        System.out.println("=========================================================");
    }

}