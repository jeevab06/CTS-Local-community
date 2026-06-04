// Exercise 29: PatternMatchingSwitch
// Module: Module 3 - Core Java
// Description: Uses pattern matching in switch expressions for different object types.

public class PatternMatchingSwitch {
    public static void main(String[] args) {
        Object value = 42;
        String description = switch (value) {
            case Integer number -> "Integer: " + number;
            case String text -> "String: " + text;
            case Double decimal -> "Double: " + decimal;
            default -> "Unknown type";
        };
        System.out.println(description);
    }
}