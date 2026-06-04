// Exercise 26: LambdaDemo
// Module: Module 3 - Core Java
// Description: Sorts a list of strings using a lambda expression.

import java.util.ArrayList;
import java.util.List;

public class LambdaDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Ravi", "Asha", "Priya"));
        names.sort((first, second) -> first.compareToIgnoreCase(second));
        System.out.println(names);
    }
}