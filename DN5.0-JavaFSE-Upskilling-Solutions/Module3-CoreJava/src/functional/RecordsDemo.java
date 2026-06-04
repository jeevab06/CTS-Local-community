// Exercise 28: RecordsDemo
// Module: Module 3 - Core Java
// Description: Uses a record and filters record data with streams.

import java.util.List;

record Person(String name, int age) {}

public class RecordsDemo {
    public static void main(String[] args) {
        List<Person> people = List.of(new Person("Asha", 25), new Person("Ravi", 17), new Person("Priya", 31));
        people.stream().filter(person -> person.age() >= 18).forEach(person -> System.out.println(person.name()));
    }
}