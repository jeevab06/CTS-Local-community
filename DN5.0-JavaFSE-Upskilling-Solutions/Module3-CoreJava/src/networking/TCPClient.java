// Exercise 34: TCPClient
// Module: Module 3 - Core Java
// Description: Connects to the local TCP server and exchanges a simple line of text.

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {
            writer.println("Hello from client");
            System.out.println(reader.readLine());
        } catch (Exception exception) {
            System.out.println("Client error: " + exception.getMessage());
        }
    }
}