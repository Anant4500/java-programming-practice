package loops;

public class EnhancedForLoop {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Array Elements:");

        for (int num : numbers) {
            System.out.println(num);
        }

        // Calculate sum of array elements
        int sum = 0;

        for (int num : numbers) {
            sum = sum + num;
        }

        System.out.println("Total Sum: " + sum);
    }
}