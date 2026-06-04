// Exercise 2: SimpleCalculator
// Module: Module 3 - Core Java
// Description: Performs basic arithmetic operations using Scanner input.

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter first number: ");
            double first = scanner.nextDouble();
            System.out.print("Enter second number: ");
            double second = scanner.nextDouble();
            System.out.print("Enter operator (+, -, *, /): ");
            char operator = scanner.next().charAt(0);

            double result;
            switch (operator) {
                case '+':
                    result = first + second;
                    break;
                case '-':
                    result = first - second;
                    break;
                case '*':
                    result = first * second;
                    break;
                case '/':
                    if (second == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    result = first / second;
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operator");
            }

            System.out.println("Result: " + result);
        }
    }
}