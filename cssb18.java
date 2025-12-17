//Q18.Write a Java program to calculate water bill using slab rates (≤1000 liters free, next 2000 @ ₹5, above @ ₹10 per 1000 liters).
public class cssb18 {
    public static void main(String[] args) {
        int litersConsumed = 3500; 
        double billAmount = 0.0;

        if (litersConsumed <= 1000) {
            billAmount = 0.0;
        } else if (litersConsumed <= 3000) {
            billAmount = (litersConsumed - 1000) * 5.0 / 1000;
        } else {
            billAmount = (2000 * 5.0 / 1000) + ((litersConsumed - 3000) * 10.0 / 1000);
        }

        System.out.println("Liters Consumed: " + litersConsumed);
        System.out.println("Total Water Bill Amount: ₹" + billAmount);
    }
}