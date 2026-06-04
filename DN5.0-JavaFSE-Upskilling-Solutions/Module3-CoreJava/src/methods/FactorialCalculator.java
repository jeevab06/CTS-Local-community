// Exercise 11: FactorialCalculator
// Module: Module 3 - Core Java
// Description: Calculates factorial using a loop.

public class FactorialCalculator {
    public static void main(String[] args) {
        int number = 5;
        long factorial = 1L;
        for (int i = 2; i <= number; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + number + " is " + factorial);
    }
}