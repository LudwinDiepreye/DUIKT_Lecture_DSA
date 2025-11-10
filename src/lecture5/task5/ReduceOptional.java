package lecture5.task5;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ReduceOptional {
    public static void main(String[] args) {
        List<Integer> values = Arrays.asList(3, 5, 7, 2, 8, 6);

        // Calculate sum using reduce
        System.out.println("Sum using reduce()");
        Optional<Integer> sum = values.stream()
                .reduce((a, b) -> a + b);
        sum.ifPresent(s -> System.out.println("Sum: " + s));

        // Alternative with identity value
        int sumWithIdentity = values.stream()
                .reduce(0, Integer::sum);
        System.out.println("Sum (with identity): " + sumWithIdentity);

        // Find minimum value using reduce
        System.out.println("\nMinimum using reduce()");
        Optional<Integer> min = values.stream()
                .reduce((a, b) -> a < b ? a : b);
        min.ifPresent(m -> System.out.println("Minimum: " + m));

        // Alternative using Integer::min
        Optional<Integer> minAlt = values.stream()
                .reduce(Integer::min);
        minAlt.ifPresent(m -> System.out.println("Minimum (alt): " + m));

        // Find maximum value using reduce
        System.out.println("\nMaximum using reduce()");
        Optional<Integer> max = values.stream()
                .reduce((a, b) -> a > b ? a : b);
        max.ifPresent(m -> System.out.println("Maximum: " + m));

        // Alternative using Integer::max
        Optional<Integer> maxAlt = values.stream()
                .reduce(Integer::max);
        maxAlt.ifPresent(m -> System.out.println("Maximum (alt): " + m));

        // Find first number greater than 4
        System.out.println("\nFirst number > 4 using findFirst()");
        Optional<Integer> first = values.stream()
                .filter(n -> n > 4)
                .findFirst();
        first.ifPresent(f -> System.out.println("First number > 4: " + f));

        // Find any number greater than 4
        System.out.println("\nAny number > 4 using findAny()");
        Optional<Integer> any = values.stream()
                .filter(n -> n > 4)
                .findAny();
        any.ifPresent(a -> System.out.println("Any number > 4: " + a));

        // Demonstrate the difference between findFirst and findAny with parallel stream
        System.out.println("\nDifference with Parallel Stream");
        Optional<Integer> firstParallel = values.parallelStream()
                .filter(n -> n > 4)
                .findFirst();
        firstParallel.ifPresent(f -> System.out.println("findFirst (parallel): " + f));

        Optional<Integer> anyParallel = values.parallelStream()
                .filter(n -> n > 4)
                .findAny();
        anyParallel.ifPresent(a -> System.out.println("findAny (parallel): " + a));
    }
}