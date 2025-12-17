//Q1.Write a Java Program to calculate different discount for different Bill amount
public class cssb1 {
    public static void main(String[] args) {
        double billAmount = 750.0; 
        double discount;
        
        switch ((int)(billAmount / 100)) {
            case 0:
            case 1:
            case 2:
                discount = billAmount * 0.05; 
                break;
            case 3:
            case 4:
            case 5:
                discount = billAmount * 0.10; 
                break;
            case 6:
            case 7:
            case 8:
                discount = billAmount * 0.15; 
                break;
            default:
                discount = billAmount * 0.20; 
                break;
        }
        
        double finalAmount = billAmount - discount;
        System.out.println("Original Bill Amount: $" + billAmount);
        System.out.println("Discount: $" + discount);
        System.out.println("Final Bill Amount after Discount: $" + finalAmount);
    }
}