// Exercise 27: StreamAPIDemo
// Module: Module 3 - Core Java
// Description: Filters even numbers from a list using the Stream API.

import java.util.List;

public class StreamAPIDemo {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        numbers.stream().filter(number -> number % 2 == 0).forEach(System.out::println);
    }
}