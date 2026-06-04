// Exercise 16: PalindromeChecker
// Module: Module 3 - Core Java
// Description: Normalizes text and checks whether it reads the same forward and backward.

public class PalindromeChecker {
    public static void main(String[] args) {
        String text = "A man, a plan, a canal: Panama";
        String normalized = text.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(normalized).reverse().toString();
        System.out.println(text + (normalized.equals(reversed) ? " is a palindrome" : " is not a palindrome"));
    }
}