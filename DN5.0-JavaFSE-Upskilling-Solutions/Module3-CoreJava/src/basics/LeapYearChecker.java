// Exercise 4: LeapYearChecker
// Module: Module 3 - Core Java
// Description: Applies leap-year rules using divisible-by-4, 100, and 400 logic.

public class LeapYearChecker {
    public static void main(String[] args) {
        int year = 2024;
        boolean leapYear = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        System.out.println(year + (leapYear ? " is a leap year" : " is not a leap year"));
    }
}