// Exercise 22: FileWriting
// Module: Module 3 - Core Java
// Description: Writes a simple message to output.txt.

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileWriting {
    public static void main(String[] args) {
        Path outputFile = Path.of("output.txt");
        try {
            Files.writeString(outputFile, "Community portal file output\n");
            System.out.println("Data written to " + outputFile.toAbsolutePath());
        } catch (IOException exception) {
            System.out.println("Unable to write file: " + exception.getMessage());
        }
    }
}