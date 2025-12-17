//Q3.Write a Java Program to check whether a person is eligible for senior citizen benefits (age ≥ 60)
public class cssb3 {
    public static void main(String[] args) {
        int age = 65; // Example age
        String eligibility;

        switch (age >= 60 ? 1 : 0) {
            case 1:
                eligibility = "Eligible for senior citizen benefits";
                break;
            case 0:
                eligibility = "Not eligible for senior citizen benefits";
                break;
            default:
                eligibility = "Invalid age";
                break;
        }

        System.out.println("Age: " + age + " - " + eligibility);
    }
}   