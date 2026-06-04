// Exercise 25: HashMapDemo
// Module: Module 3 - Core Java
// Description: Stores student IDs and names in a HashMap.

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();
        students.put(101, "Asha");
        students.put(102, "Priya");
        System.out.println(students);
    }
}