// Exercise 20: TryCatchDemo
// Module: Module 3 - Core Java
// Description: Catches an ArithmeticException caused by division by zero.

public class TryCatchDemo {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException exception) {
            System.out.println("Cannot divide by zero: " + exception.getMessage());
        }
    }
}