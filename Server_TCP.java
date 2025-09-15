import java.io.*;
import java.net.*;

public class Server_TCP {

    private static final int PORT = 5000;

    public static void main(String[] args) {
        // Try-with-resources ensures resources are closed automatically
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT);
            System.out.println("Waiting for a client...");

            // Wait for a client connection
            try (Socket clientSocket = serverSocket.accept();
                 DataInputStream input = new DataInputStream(
                         new BufferedInputStream(clientSocket.getInputStream()))) {

                System.out.println("Client connected: " + clientSocket.getInetAddress());

                String message;

                // Read messages from client until "Over" is received
                while (true) {
                    message = input.readUTF();
                    if ("Over".equalsIgnoreCase(message)) {
                        System.out.println("Termination signal received. Closing connection.");
                        break;
                    }
                    System.out.println("Received: " + message);
                }

            } catch (IOException e) {
                System.err.println("Error handling client: " + e.getMessage());
            }

        } catch (IOException e) {
            System.err.println("Server exception: " + e.getMessage());
        }
    }
}
