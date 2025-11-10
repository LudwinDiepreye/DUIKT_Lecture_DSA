package lecture5.task6;

import java.util.List;
import java.util.stream.Collectors;

public class AdvancedStreams {
    public static void main(String[] args) {
        List<String> courses = List.of("Java", "Python", "C++", "JavaScript", "Kotlin");

        // Filter courses starting with "J"
        System.out.println("Courses starting with 'J'");
        List<String> jCourses = courses.stream()
                .filter(course -> course.startsWith("J"))
                .toList();
        jCourses.forEach(System.out::println);

        // Join them into comma-separated string
        System.out.println("\nComma-separated string");
        String joined = courses.stream()
                .filter(course -> course.startsWith("J"))
                .collect(Collectors.joining(", "));
        System.out.println(joined);

        // Count the total number of characters in those course names
        System.out.println("\nTotal character count");
        int totalChars = courses.stream()
                .filter(course -> course.startsWith("J"))
                .mapToInt(String::length)
                .sum();
        System.out.println("Total characters in 'J' courses: " + totalChars);

        // Alternative using reduce
        int totalCharsReduce = courses.stream()
                .filter(course -> course.startsWith("J"))
                .map(String::length)
                .reduce(0, Integer::sum);
        System.out.println("Total characters (using reduce): " + totalCharsReduce);

        // Bonus: Show all operations together
        System.out.println("\nCombined Operations");
        courses.stream()
                .filter(course -> course.startsWith("J"))
                .peek(course -> System.out.println("Processing: " + course))
                .map(course -> course + " (" + course.length() + " chars)")
                .forEach(System.out::println);
    }
}