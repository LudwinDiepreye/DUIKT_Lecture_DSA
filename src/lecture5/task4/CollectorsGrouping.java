package lecture5.task4;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsGrouping {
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

        // Group people by city
        System.out.println("Group People by City");
        Map<String, List<Person>> peopleByCity = people.stream()
                .collect(Collectors.groupingBy(Person::getCity));

        peopleByCity.forEach((city, cityPeople) -> {
            System.out.println(city + ":");
            cityPeople.forEach(p -> System.out.println("  - " + p));
        });

        // Count how many people live in each city
        System.out.println("\nCount People per City");
        Map<String, Long> countByCity = people.stream()
                .collect(Collectors.groupingBy(
                        Person::getCity,
                        Collectors.counting()
                ));

        countByCity.forEach((city, count) ->
                System.out.println(city + ": " + count + " people"));

        // Create a list the of names of people older than 25
        System.out.println("\nNames of People Older than 25");
        List<String> namesOver25 = people.stream()
                .filter(p -> p.getAge() > 25)
                .map(Person::getName)
                .toList();

        namesOver25.forEach(System.out::println);
    }
}
