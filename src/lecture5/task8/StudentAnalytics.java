package lecture5.task8;

import java.util.*;
import java.util.stream.Collectors;


public class StudentAnalytics {
    private List<Student> students;

    public StudentAnalytics(List<Student> students) {
        this.students = students;
    }

    // Calculate the average grade of all students
    public double calculateOverallAverage() {
        return students.stream()
                .mapToDouble(Student::getAverageGrade)
                .average()
                .orElse(0.0);
    }

    // Find a group with the highest average grade
    public String findBestGroup() {
        Map<String, Double> groupAverages = students.stream()
                .collect(Collectors.groupingBy(
                        Student::getGroup,
                        Collectors.averagingDouble(Student::getAverageGrade)
                ));

        return groupAverages.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(entry -> entry.getKey() + " (avg: " +
                        String.format("%.2f", entry.getValue()) + ")")
                .orElse("No groups found");
    }

    // Print top 3 students by grade
    public void printTopStudents(int count) {
        System.out.println("Top " + count + " Students");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getAverageGrade).reversed())
                .limit(count)
                .forEach(student -> System.out.println(student));
    }

    // Additional: Group statistics
    public void printGroupStatistics() {
        System.out.println("\nGroup Statistics");
        Map<String, List<Student>> byGroup = students.stream()
                .collect(Collectors.groupingBy(Student::getGroup));

        byGroup.forEach((group, groupStudents) -> {
            double avg = groupStudents.stream()
                    .mapToDouble(Student::getAverageGrade)
                    .average()
                    .orElse(0.0);

            System.out.printf("Group %s: %d students, Average: %.2f%n",
                    group, groupStudents.size(), avg);
        });
    }

    public static void main(String[] args) {
        // Create sample data
        List<Student> students = Arrays.asList(
                new Student("Olena Koval", 20, 95.5, "CS-101"),
                new Student("Andriy Petrenko", 21, 88.3, "CS-101"),
                new Student("Maria Shevchenko", 19, 92.7, "CS-102"),
                new Student("Ivan Sydorenko", 22, 85.9, "CS-102"),
                new Student("Kateryna Bondar", 20, 91.2, "CS-101"),
                new Student("Dmytro Kovalenko", 21, 87.4, "CS-103"),
                new Student("Sofia Melnyk", 19, 94.8, "CS-102"),
                new Student("Petro Tkachenko", 22, 89.6, "CS-103"),
                new Student("Yulia Moroz", 20, 96.1, "CS-101"),
                new Student("Maksym Kravchenko", 21, 83.5, "CS-103")
        );

        StudentAnalytics analytics = new StudentAnalytics(students);

        // Calculate overall average
        System.out.println("Overall Statistics");
        double overallAvg = analytics.calculateOverallAverage();
        System.out.printf("Average grade of all students: %.2f%n", overallAvg);

        // Find the best group
        System.out.println("\nBest Group");
        String bestGroup = analytics.findBestGroup();
        System.out.println("Group with highest average: " + bestGroup);

        // Print top 3 students
        System.out.println();
        analytics.printTopStudents(3);

        // Additional statistics
        analytics.printGroupStatistics();

        // Bonus: Students by age range
        System.out.println("\nStudents by Age");
        Map<Integer, List<Student>> byAge = students.stream()
                .collect(Collectors.groupingBy(Student::getAge));
        byAge.forEach((age, ageStudents) ->
                System.out.println("Age " + age + ": " + ageStudents.size() + " students"));
    }
}
