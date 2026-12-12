package loops;

public class NestedLoops {
    public static void main(String[] args) {

        // Square Star Pattern
        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        //Right - angled triangle
        System.out.println("\nTriangle Pattern:");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }



    }
}