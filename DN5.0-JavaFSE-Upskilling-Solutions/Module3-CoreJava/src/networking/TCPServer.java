// Exercise 34: TCPServer
// Module: Module 3 - Core Java
// Description: Opens a ServerSocket and echoes a simple message to a client.

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("TCP server waiting on port 5000...");
            try (Socket socket = serverSocket.accept();
                 BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {
                String message = reader.readLine();
                writer.println("Server received: " + message);
            }
        } catch (Exception exception) {
            System.out.println("Server error: " + exception.getMessage());
        }
    }
}