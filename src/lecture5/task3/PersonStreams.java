package lecture5.task3;


import java.util.List;
import java.util.Comparator;
import java.util.Optional;


public class PersonStreams {
    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("Olena", 25, "Kyiv"),
                new Person("Andriy", 32, "Lviv"),
                new Person("Maria", 28, "Kyiv"),
                new Person("Ivan", 22, "Odesa"),
                new Person("Kateryna", 35, "Kyiv"),
                new Person("Dmytro", 27, "Lviv"),
                new Person("Sofia", 29, "Kyiv"),
                new Person("Petro", 31, "Odesa")
        );

        // Print all people younger than 30
        System.out.println("People younger than 30");
        people.stream()
                .filter(p -> p.getAge() < 30)
                .forEach(System.out::println);

        // Gets the list of names in uppercase
        System.out.println("\nNames in UPPERCASE");
        List<String> uppercaseNames = people.stream()
                .map(p -> p.getName().toUpperCase())
                .toList();
        uppercaseNames.forEach(System.out::println);

        // Check if all people live in Kyiv
        System.out.println("\nCheck if all live in Kyiv");
        boolean allInKyiv = people.stream()
                .allMatch(p -> p.getCity().equals("Kyiv"));
        System.out.println("All people live in Kyiv: " + allInKyiv);

        // Find the oldest person
        System.out.println("\nOldest Person");
        Optional<Person> oldest = people.stream()
                .max(Comparator.comparingInt(Person::getAge));
        oldest.ifPresent(p -> System.out.println("Oldest person: " + p));
    }
}
