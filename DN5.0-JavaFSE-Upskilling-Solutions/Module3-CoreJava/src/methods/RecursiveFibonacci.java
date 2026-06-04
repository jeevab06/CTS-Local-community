// Exercise 13: RecursiveFibonacci
// Module: Module 3 - Core Java
// Description: Computes Fibonacci numbers recursively.

public class RecursiveFibonacci {
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        System.out.println("Fibonacci(10) = " + fibonacci(10));
    }
}