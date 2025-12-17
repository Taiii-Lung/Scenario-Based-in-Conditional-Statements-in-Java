//Q4.Write a Java program to display mobile Battery Javaheck – "Low Battery", "50% Javaonsumed", or "Battery Full".
public class cssb4 {
    public static void main(String[] args) {
        int batteryPercentage = 45; // Example battery percentage
        String batteryStatus;

        switch (batteryPercentage / 10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                batteryStatus = "Low Battery";
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                batteryStatus = "50% Consumed";
                break;
            case 9:
            case 10:
                batteryStatus = "Battery Full";
                break;
            default:
                batteryStatus = "Invalid battery percentage";
                break;
        }

        System.out.println("Battery Percentage: " + batteryPercentage + "% - " + batteryStatus);
    }
}