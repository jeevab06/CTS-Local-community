// Exercise 5: MultiplicationTable
// Module: Module 3 - Core Java
// Description: Prints the multiplication table from 1 to 10.

public class MultiplicationTable {
    public static void main(String[] args) {
        int number = 7;
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }
}