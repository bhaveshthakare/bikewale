package bikewale.com;

public class Customer {

    private String customerName;
    private String mobileNumber;
    private String email;
    private String city;
    private String address;
    private String pincode;
    private String aadhaarNumber;

    // Default Constructor
    public Customer() {

    }

    // Parameterized Constructor
    public Customer(String customerName, String mobileNumber, String email,
                    String city, String address, String pincode,
                    String aadhaarNumber) {

        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.city = city;
        this.address = address;
        this.pincode = pincode;
        this.aadhaarNumber = aadhaarNumber;
    }

    // Getter & Setter for Customer Name
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // Getter & Setter for Mobile Number
    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    // Getter & Setter for Email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter & Setter for City
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // Getter & Setter for Address
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Getter & Setter for Pincode
    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    // Getter & Setter for Aadhaar Number
    public String getAadhaarNumber() {
        return aadhaarNumber;
    }

    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    // Display Customer Details
    public void displayCustomerDetails() {

        System.out.println("\n========== CUSTOMER DETAILS ==========");

        System.out.println("Customer Name : " + customerName);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("Email         : " + email);
        System.out.println("City          : " + city);
        System.out.println("Address       : " + address);
        System.out.println("Pincode       : " + pincode);
        System.out.println("Aadhaar No    : " + aadhaarNumber);

        System.out.println("======================================");
    }
}