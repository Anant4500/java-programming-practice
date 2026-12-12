package basics;

public class RelationalLogicalOperators {
    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // Relational operators
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        // Logical operators
        System.out.println("AND: " + (a > b && b > 0));
        System.out.println("OR: " + (a > b || b < 0));
        System.out.println("NOT: " + !(a > b));
    }
}