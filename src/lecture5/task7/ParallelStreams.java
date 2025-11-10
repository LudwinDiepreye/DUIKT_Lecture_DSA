package lecture5.task7;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParallelStreams {
    public static void main(String[] args) {
        // Create a list of numbers from 1 to 10,000,000
        List<Integer> numbers = IntStream.rangeClosed(1, 10_000_000)
                .boxed()
                .collect(Collectors.toList());

        System.out.println("List size: " + numbers.size());
        System.out.println("Available processors: " +
                Runtime.getRuntime().availableProcessors());

        // Calculate sum using normal stream
        System.out.println("\nSequential Stream");
        long startSequential = System.currentTimeMillis();
        long sumSequential = numbers.stream()
                .mapToLong(Integer::longValue)
                .sum();
        long endSequential = System.currentTimeMillis();
        long timeSequential = endSequential - startSequential;

        System.out.println("Sum: " + sumSequential);
        System.out.println("Time: " + timeSequential + " ms");

        // Calculate sum using parallel stream
        System.out.println("\nParallel Stream");
        long startParallel = System.currentTimeMillis();
        long sumParallel = numbers.parallelStream()
                .mapToLong(Integer::longValue)
                .sum();
        long endParallel = System.currentTimeMillis();
        long timeParallel = endParallel - startParallel;

        System.out.println("Sum: " + sumParallel);
        System.out.println("Time: " + timeParallel + " ms");

        // Compare performance
        System.out.println("\nPerformance Comparison");
        System.out.println("Sequential time: " + timeSequential + " ms");
        System.out.println("Parallel time: " + timeParallel + " ms");

        if (timeParallel < timeSequential) {
            double speedup = (double) timeSequential / timeParallel;
            System.out.println("Parallel is " +
                    String.format("%.2f", speedup) + "x faster");
        } else {
            double slowdown = (double) timeParallel / timeSequential;
            System.out.println("Sequential is " +
                    String.format("%.2f", slowdown) + "x faster");
        }

        // Run multiple iterations for more accurate results
        System.out.println("\nRunning 5 iterations");
        long totalSeq = 0, totalPar = 0;

        for (int i = 1; i <= 5; i++) {
            long start = System.currentTimeMillis();
            numbers.stream().mapToLong(Integer::longValue).sum();
            long seqTime = System.currentTimeMillis() - start;

            start = System.currentTimeMillis();
            numbers.parallelStream().mapToLong(Integer::longValue).sum();
            long parTime = System.currentTimeMillis() - start;

            totalSeq += seqTime;
            totalPar += parTime;

            System.out.println("Iteration " + i +
                    ": Sequential=" + seqTime + "ms, Parallel=" + parTime + "ms");
        }

        System.out.println("\nAverage Sequential: " + (totalSeq / 5.0) + " ms");
        System.out.println("Average Parallel: " + (totalPar / 5.0) + " ms");
    }
}
