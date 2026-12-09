package assign_8_3;

import java.util.ArrayList;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();

        // Add people
        people.add(new Person("Sandesh", 25, "Helsinki"));
        people.add(new Person("Sudhir", 21, "Espoo"));
        people.add(new Person("Anamol", 23, "Helsinki"));
        people.add(new Person("Manik", 22, "Vantaa"));
        people.add(new Person("Ram", 19, "Espoo"));

        // Sort people by age
        people.sort(Comparator.comparing(person -> person.getAge()));

        // Remove people who are not from Helsinki
        people.removeIf(person -> !person.getCity().equals("Helsinki"));

        // Display people
        System.out.println("People from Helsinki, sorted by age:");

        people.forEach(person ->
                System.out.println(person.getName() + " - " + person.getAge())
        );
    }
}