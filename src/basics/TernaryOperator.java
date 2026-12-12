package basics;

public class TernaryOperator {
    public static void main(String[] args) {

        int age = 20;

        String result = (age >= 18)
                ? "Eligible"
                : "Not Eligible";

        System.out.println("Result: " + result);

        // Find greater number
        int a = 50;
        int b = 30;

        int greater = (a > b) ? a : b;

        System.out.println("Greater Number: " + greater);
    }
}