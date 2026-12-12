package basics;

public class StringConcatenation {
    public static void main(String[] args) {

        String firstName = "Alex";
        String lastName = "Smith";

        int age = 25;

        String fullName = firstName + " " + lastName;

        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);

        System.out.println("Hello, my name is "
                + fullName + " and I am "
                + age + " years old.");
    }
}