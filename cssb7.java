//Q7.Write a Java program to calculate electricity bill using slab rates (0–100 free, 101–300 = ₹5/unit, >300 = ₹10/unit) and apply surcharge if consumption exceeds 500 units.
public class cssb7 {
    public static void main(String[] args) {
        int unitsConsumed = 550; 
        double billAmount = 0.0;

        if (unitsConsumed <= 100) {
            billAmount = 0.0;
        } else if (unitsConsumed <= 300) {
            billAmount = (unitsConsumed - 100) * 5.0;
        } else {
            billAmount = (200 * 5.0) + ((unitsConsumed - 300) * 10.0);
        }

        
        if (unitsConsumed > 500) {
            billAmount += billAmount * 0.1; 

        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Total Bill Amount: ₹" + billAmount);
    }
    }
}