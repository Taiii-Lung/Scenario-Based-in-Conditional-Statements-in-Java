//Q17.Write a Java program to assign different ticket prices based on day of the week (weekday/weekend).
public class cssb17 {
    public static void main(String[] args) {
        String dayOfWeek = "Saturday"; 
        double ticketPrice;

        switch (dayOfWeek) {
            case "Monday":
            case "Tuesday":
            case "Wednesday":
            case "Thursday":
            case "Friday":
                ticketPrice = 15.0; 
                break;
            case "Saturday":
            case "Sunday":
                ticketPrice = 20.0; 
                break;
            default:
                ticketPrice = 0.0; 
                System.out.println("Invalid day of the week");
                return;
        }

        System.out.println("Day: " + dayOfWeek + " - Ticket Price: $" + ticketPrice);
    }
}