//Q12.Write a Java program to show weather condition (cold, pleasant, hot, heatwave) based on temperature.
public class cssb12 {
    public static void main(String[] args) {
        int temperature = 45; 
        String weatherCondition;

        if (temperature < 15) {
            weatherCondition = "Cold";
        } else if (temperature >= 15 && temperature < 25) {
            weatherCondition = "Pleasant";
        } else if (temperature >= 25 && temperature < 35) {
            weatherCondition = "Hot";
        } else {
            weatherCondition = "Heatwave";
        }

        System.out.println("Temperature: " + temperature + "°C - Weather Condition: " + weatherCondition);
    }
}