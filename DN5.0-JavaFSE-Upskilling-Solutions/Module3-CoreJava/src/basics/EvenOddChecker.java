// Exercise 3: EvenOddChecker
// Module: Module 3 - Core Java
// Description: Checks whether a number is even or odd using the modulus operator.

public class EvenOddChecker {
    public static void main(String[] args) {
        int number = 17;
        System.out.println(number + (number % 2 == 0 ? " is even" : " is odd"));
    }
}