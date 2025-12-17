//Q13.Write a Java program to display mobile battery status (full, moderate, low).
public class cssb13 {
    public static void main(String[] args) {
        int batteryPercentage = 45; 

        if (batteryPercentage >= 80) {
            System.out.println("Battery Status: Full");
        } else if (batteryPercentage >= 30) {
            System.out.println("Battery Status: Moderate");
        } else {
            System.out.println("Battery Status: Low");
        }
    }
}