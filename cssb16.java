//Q16.Write a Java program to validate a mobile number . If it has 10 or more digits, print “Valid Number”, otherwise print “Invalid Number”.
public class cssb16 {
    public static void main(String[] args) {
        String mobileNumber = "9876543210"; // Example mobile number

        if (mobileNumber.length() >= 10) {
            System.out.println("Valid Number");
        } else {
            System.out.println("Invalid Number");
        }
    }
}