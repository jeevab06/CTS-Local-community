// Exercise 14: ArraySumAverage
// Module: Module 3 - Core Java
// Description: Reads an array from input, then prints the sum and average.

import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter array size: ");
            int size = scanner.nextInt();
            int[] numbers = new int[size];
            int sum = 0;
            for (int i = 0; i < size; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                numbers[i] = scanner.nextInt();
                sum += numbers[i];
            }
            double average = size == 0 ? 0.0 : (double) sum / size;
            System.out.println("Sum = " + sum);
            System.out.println("Average = " + average);
        }
    }
}