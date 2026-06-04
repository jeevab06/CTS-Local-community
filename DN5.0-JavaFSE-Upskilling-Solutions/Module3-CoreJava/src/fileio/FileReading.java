// Exercise 23: FileReading
// Module: Module 3 - Core Java
// Description: Reads and displays the contents of output.txt.

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReading {
    public static void main(String[] args) {
        Path outputFile = Path.of("output.txt");
        try {
            System.out.println(Files.readString(outputFile));
        } catch (IOException exception) {
            System.out.println("Unable to read file: " + exception.getMessage());
        }
    }
}