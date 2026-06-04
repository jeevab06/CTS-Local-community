// Exercise 12: MethodOverloading
// Module: Module 3 - Core Java
// Description: Demonstrates overloaded add methods for different argument counts.

public class MethodOverloading {
    public static int add(int first, int second) {
        return first + second;
    }

    public static double add(double first, double second) {
        return first + second;
    }

    public static int add(int first, int second, int third) {
        return first + second + third;
    }

    public static void main(String[] args) {
        System.out.println(add(2, 3));
        System.out.println(add(2.5, 4.5));
        System.out.println(add(1, 2, 3));
    }
}