package lecture5.task1;

import java.util.function.*;

public class FunctionalDemo {
    public static void main(String[] args) {
        // Predicate<String> - checks if string starts with an uppercase letter
        Predicate<String> startsWithUppercase = str ->
                !str.isEmpty() && Character.isUpperCase(str.charAt(0));

        System.out.println("Predicate Demo");
        System.out.println("'Hello' starts with uppercase: " + startsWithUppercase.test("Hello"));
        System.out.println("'world' starts with uppercase: " + startsWithUppercase.test("world"));

        // Function<String, Integer> - returns length of string
        Function<String, Integer> stringLength = str -> str.length();

        System.out.println("\nFunction Demo");
        System.out.println("Length of 'Java': " + stringLength.apply("Java"));
        System.out.println("Length of 'Programming': " + stringLength.apply("Programming"));

        // Supplier<Double> - generates random number between 0 and 1
        Supplier<Double> randomSupplier = () -> Math.random();

        System.out.println("\nSupplier Demo");
        System.out.println("Random number 1: " + randomSupplier.get());
        System.out.println("Random number 2: " + randomSupplier.get());

        // Consumer<String> - print's text in uppercase
        Consumer<String> uppercasePrinter = str ->
                System.out.println(str.toUpperCase());

        System.out.println("\nConsumer Demo");
        System.out.print("Original: 'hello world' -> ");
        uppercasePrinter.accept("hello world");
        System.out.print("Original: 'java streams' -> ");
        uppercasePrinter.accept("java streams");
    }
}
