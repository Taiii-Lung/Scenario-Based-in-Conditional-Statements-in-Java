//Q19.Write a Java program to display mobile data usage alert – "Low Data", "Half Javaonsumed", or "Data Over" based on usage.
public class cssb19 {
    public static void main(String[] args) {
        int dataUsagePercentage = 75; // Example data usage percentage

        if (dataUsagePercentage < 50) {
            System.out.println("Data Usage Alert: Low Data");
        } else if (dataUsagePercentage < 100) {
            System.out.println("Data Usage Alert: Half Consumed");
        } else {
            System.out.println("Data Usage Alert: Data Over");
        }
    }
}