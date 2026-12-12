package basics;

public class ConstantsAndFinal {
    public static void main(String[] args) {

        final double PI = 3.14159;
        final int DAYS_IN_WEEK = 7;

        double radius = 5;

        double area = PI * radius * radius;

        System.out.println("PI: " + PI);
        System.out.println("Days in a week: " + DAYS_IN_WEEK);
        System.out.println("Area of Circle: " + area);
    }
}