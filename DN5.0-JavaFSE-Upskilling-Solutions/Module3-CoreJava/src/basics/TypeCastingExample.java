// Exercise 7: TypeCastingExample
// Module: Module 3 - Core Java
// Description: Shows narrowing and widening conversions.

public class TypeCastingExample {
    public static void main(String[] args) {
        double decimalValue = 98.89;
        int integerValue = (int) decimalValue;
        int count = 42;
        double promotedValue = count;

        System.out.println("Double to int: " + integerValue);
        System.out.println("Int to double: " + promotedValue);
    }
}