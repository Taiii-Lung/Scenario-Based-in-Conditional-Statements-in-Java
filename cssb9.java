//Q9.Write a Java program to check if withdrawal amount ≤ balance and is a multiple of 100 (ATM Withdrawal Validation).
public class cssb9 {
    public static void main(String[] args) {
        double balance = 5000.0; 
        double withdrawalAmount = 1300.0; 

        if (withdrawalAmount <= balance && withdrawalAmount % 100 == 0) {
            balance -= withdrawalAmount;
            System.out.println("Withdrawal successful. New balance: ₹" + balance);
        } else {
            if (withdrawalAmount > balance) {
                System.out.println("Insufficient balance for the withdrawal.");
            }
            if (withdrawalAmount % 100 != 0) {
                System.out.println("Withdrawal amount must be a multiple of 100.");
            }
        }
    }
}