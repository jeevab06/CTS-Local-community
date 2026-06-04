// Exercise 8: OperatorPrecedence
// Module: Module 3 - Core Java
// Description: Demonstrates how Java evaluates expressions using operator precedence.

public class OperatorPrecedence {
    public static void main(String[] args) {
        int result = 10 + 2 * 3 - 4 / 2;
        int groupedResult = (10 + 2) * (3 - 4) / 2;

        System.out.println("Result: " + result);
        System.out.println("Grouped result: " + groupedResult);
        System.out.println("Multiplication and division run before addition and subtraction.");
    }
}