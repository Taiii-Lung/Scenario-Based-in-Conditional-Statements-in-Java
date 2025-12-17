//Q5.Write a Java program to check if temperature is above 100 (fever check).
public class cssb5 {
    public static void main(String[] args) {
        int temperature = 102; // Example temperature in Fahrenheit
        String feverStatus;

        switch (temperature > 100 ? 1 : 0) {
            case 1:
                feverStatus = "Fever detected";
                break;
            case 0:
                feverStatus = "No fever";
                break;
            default:
                feverStatus = "Invalid temperature";
                break;
        }

        System.out.println("Temperature: " + temperature + "°F - " + feverStatus);
    }
}