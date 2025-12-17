//Q11.Write a Java program to apply discount based on purchase amount.
public class cssb11 {
    public static void main(String[] args) {
        double purchaseAmount = 1200.0; 
        double discount = 0.0;

        if (purchaseAmount > 1000) {
            discount = purchaseAmount * 0.10; 
        } else if (purchaseAmount >= 500) {
            discount = purchaseAmount * 0.05; 
        }

        double finalAmount = purchaseAmount - discount;
        System.out.println("Purchase Amount: ₹" + purchaseAmount);
        System.out.println("Discount Applied: ₹" + discount);
        System.out.println("Final Amount to be Paid: ₹" + finalAmount);
    }
}