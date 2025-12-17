//Q10.Write a Java program to print "Stop / Ready / Go" based on traffic light color.
public class cssb10 {
    public static void main(String[] args) {
        String trafficLightColor = "Green"; 

        switch (trafficLightColor) {
            case "Red":
                System.out.println("Stop");
                break;
            case "Yellow":
                System.out.println("Ready");
                break;
            case "Green":
                System.out.println("Go");
                break;
            default:
                System.out.println("Invalid traffic light color");
                break;
        }
    }
}