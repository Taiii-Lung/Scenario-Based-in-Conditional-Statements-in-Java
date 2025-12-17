//Q6.Write a Java program to check pass/fail based on marks (marks ≥ 35 = pass).
public class cssb6 {
    public static void main(String[] args) {
        int marks = 40; // Example marks
        String result;

        switch (marks >= 35 ? 1 : 0) {
            case 1:
                result = "Pass";
                break;
            case 0:
                result = "Fail";
                break;
            default:
                result = "Invalid marks";
                break;
        }

        System.out.println("Marks: " + marks + " - " + result);
    }
}  