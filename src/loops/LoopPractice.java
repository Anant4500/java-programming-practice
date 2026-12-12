package loops;

public class LoopPractice {
    public static void main(String[] args) {

        // Factorial of a Number
        int number = 5;
        int factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }

        System.out.println("Factorial: " + factorial);


        // Example 2 : Reverse a Number

//        int number = 12345;
//        int reverse = 0;
//
//        while (number > 0) {
//
//            int digit = number % 10;
//
//            reverse = reverse * 10 + digit;
//
//            number = number / 10;
//        }
//
//        System.out.println("Reverse: " + reverse);


        // Example 3 : Count digits in a number

//        int number = 12345;
//        int count = 0;
//
//        while (number > 0) {
//            number = number / 10;
//            count++;
//        }
//
//        System.out.println("Total Digits: " + count);


        // Example 4 : Check Whether a number is prime

//        int number = 17;
//        boolean isPrime = true;
//
//        if (number <= 1) {
//            isPrime = false;
//        }
//
//        for (int i = 2; i <= number / i; i++) {
//
//            if (number % i == 0) {
//                isPrime = false;
//                break;
//            }
//        }
//
//        if (isPrime) {
//            System.out.println("Prime Number");
//        } else {
//            System.out.println("Not a Prime Number");
//        }


    }
}