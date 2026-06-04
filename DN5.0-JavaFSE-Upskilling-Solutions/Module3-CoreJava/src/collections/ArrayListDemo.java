// Exercise 24: ArrayListDemo
// Module: Module 3 - Core Java
// Description: Manages a list of student names using ArrayList.

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.add("Asha");
        students.add("Ravi");
        students.add("Priya");
        students.remove("Ravi");
        System.out.println(students);
    }
}