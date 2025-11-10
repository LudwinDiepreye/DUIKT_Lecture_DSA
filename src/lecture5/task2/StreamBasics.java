package lecture5.task2;

import java.util.List;

public class StreamBasics {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("Using Stream API\n");

        // Print only even numbers
        System.out.println("Even numbers:");
        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(n -> System.out.print(n + " "));

        // Square each number
        System.out.println("\n\nSquared numbers:");
        numbers.stream()
                .map(n -> n * n)
                .forEach(n -> System.out.print(n + " "));

        // Calculate the sum of all squared numbers
        int sumSquared = numbers.stream()
                .map(n -> n * n)
                .reduce(0, Integer::sum);
        System.out.println("\n\nSum of squared numbers: " + sumSquared);

        System.out.println("\n\nUsing For Loop\n");

        // Print even numbers with for loop
        System.out.println("Even numbers:");
        for (int n : numbers) {
            if (n % 2 == 0) {
                System.out.print(n + " ");
            }
        }

        // Square each number with for loop
        System.out.println("\n\nSquared numbers:");
        for (int n : numbers) {
            System.out.print((n * n) + " ");
        }

        // Calculate the sum of squared numbers with for loop
        int sum = 0;
        for (int n : numbers) {
            sum += n * n;
        }
        System.out.println("\n\nSum of squared numbers: " + sum);

        System.out.println("\n\nCode Comparison");
        System.out.println("Stream API: More concise, functional, and declarative");
        System.out.println("For Loop: More verbose, imperative, but sometimes more readable");
    }
}
