// Exercise 10: NumberGuessingGame
// Module: Module 3 - Core Java
// Description: Randomly generates a number and guides the player with high/low hints.

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        int target = new Random().nextInt(100) + 1;
        try (Scanner scanner = new Scanner(System.in)) {
            int guess = 0;
            while (guess != target) {
                System.out.print("Guess a number from 1 to 100: ");
                guess = scanner.nextInt();
                if (guess < target) {
                    System.out.println("Too low");
                } else if (guess > target) {
                    System.out.println("Too high");
                }
            }
            System.out.println("Correct!");
        }
    }
}