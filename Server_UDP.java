import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server_UDP {

    private static final int PORT = 1234;
    private static final int BUFFER_SIZE = 65535;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("UDP Server started. Listening on port " + PORT);

            byte[] buffer = new byte[BUFFER_SIZE];

            while (true) {
                // Prepare packet for receiving data
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                // Receive packet
                socket.receive(packet);

                // Convert received bytes to string (up to actual length of received data)
                String message = new String(packet.getData(), 0, packet.getLength());

                System.out.println("Client: " + message);

                // Exit condition
                if (message.trim().equalsIgnoreCase("bye")) {
                    System.out.println("Client sent 'bye'. Exiting...");
                    break;
                }

                // Clear buffer for next message
                buffer = new byte[BUFFER_SIZE];
            }

        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}
