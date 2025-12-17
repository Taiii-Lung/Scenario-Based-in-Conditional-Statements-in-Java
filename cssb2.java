//Q2.Write a Java Program to check whether a person is eligible to vote (age ≥ 18)
public class cssb2 {
    public static void main(String[] args) {
        int age = 20; // Example age
        String eligibility;

        switch (age >= 18 ? 1 : 0) {
            case 1:
                eligibility = "Eligible to vote";
                break;
            case 0:
                eligibility = "Not eligible to vote";
                break;
            default:
                eligibility = "Invalid age";
                break;
        }

        System.out.println("Age: " + age + " - " + eligibility);
    }
}