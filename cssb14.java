//Q14.Write a Java program to assign ticket price based on passenger age (child, adult, senior).
public class cssb14 {
    public static void main(String[] args) {
        int age = 70; 
        double ticketPrice;

        if (age < 12) {
            ticketPrice = 5.0; 
        } else if (age >= 12 && age < 60) {
            ticketPrice = 10.0; 
        } else {
            ticketPrice = 7.0; 
        }

        System.out.println("Age: " + age + " - Ticket Price: $" + ticketPrice);
    }
}