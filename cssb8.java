//Q8.Write a Java program to check if an entered PIN matches the stored ATM PIN before allowing withdrawal.
public class cssb8 {
    public static void main(String[] args) {
        int storedPin = 1234; 
        int enteredPin = 1234; 

        if (enteredPin == storedPin) {
            System.out.println("PIN matched. You can proceed with the withdrawal.");
        } else {
            System.out.println("Incorrect PIN. Access denied.");
        }
    }
}