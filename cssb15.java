//Q15.Write a Java program to check whether vehicle speed exceeds 100 km/h.
public class cssb15 {
    public static void main(String[] args) {
        int vehicleSpeed = 120; 
        if (vehicleSpeed > 100) {
            System.out.println("Speed exceeds 100 km/h. Please slow down.");
        } else {
            System.out.println("Speed is within the limit.");
        }
    }
}