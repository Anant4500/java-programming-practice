package loops;

public class DoWhileLoop {
    public static void main(String[] args) {

        int i = 1;

        do {
            System.out.print(i + " ");
            i++;

        } while (i <= 5);

        System.out.println();

        // Demonstrating at least one execution
        int number = 10;

        do {
            System.out.println("Number: " + number);
            number++;

        } while (number < 5);
    }
}