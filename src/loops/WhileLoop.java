package loops;

public class WhileLoop {
    public static void main(String[] args) {

        // Print numbers from 1 to 10
        int i = 1;

        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }

        System.out.println("\n");

        // Calculate sum of numbers from 1 to 10
        int num = 1;
        int sum = 0;

        while (num <= 10) {
            sum = sum + num;
            num++;
        }

        System.out.println("Sum: " + sum);
    }
}