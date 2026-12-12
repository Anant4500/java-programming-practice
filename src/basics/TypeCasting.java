package basics;

public class TypeCasting {
    public static void main(String[] args) {

        // Widening (Automatic)
        int num = 100;
        double decimal = num;

        System.out.println("Integer: " + num);
        System.out.println("Double: " + decimal);

        // Narrowing (Manual)
        double price = 99.99;
        int newPrice = (int) price;

        System.out.println("Original Price: " + price);
        System.out.println("Converted Price: " + newPrice);
    }
}
