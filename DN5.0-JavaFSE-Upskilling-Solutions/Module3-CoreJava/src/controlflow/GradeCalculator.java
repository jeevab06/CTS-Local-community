// Exercise 9: GradeCalculator
// Module: Module 3 - Core Java
// Description: Uses if-else logic to assign a letter grade.

public class GradeCalculator {
    public static void main(String[] args) {
        int marks = 82;
        char grade;

        if (marks >= 90) {
            grade = 'A';
        } else if (marks >= 80) {
            grade = 'B';
        } else if (marks >= 70) {
            grade = 'C';
        } else if (marks >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("Grade: " + grade);
    }
}