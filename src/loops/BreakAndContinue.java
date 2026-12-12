package loops;

public class BreakAndContinue {
    public static void main(String[] args) {

        System.out.println("Break Example:");

        for (int i = 1; i <= 10; i++) {

            if (i == 5) {
                break;
            }

            System.out.print(i + " ");
        }

        System.out.println("\n");

        System.out.println("Continue Example:");

        for (int i = 1; i <= 10; i++) {

            if (i == 5) {
                continue;
            }

            System.out.print(i + " ");
        }
    }
}