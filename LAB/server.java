import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) {
        try {
            // 1️⃣ Create a server socket
            ServerSocket serverSocket = new ServerSocket(4230);
            System.out.println("Server is running and waiting for client...");

            // 2️⃣ Wait for client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            // 3️⃣ Create input and output streams
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String message;

            // 4️⃣ Read messages continuously
            while ((message = in.readLine()) != null) {
                System.out.println("Client: " + message);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Client disconnected.");
                    break;
                }

                // ✅ Echo response back to client
                out.println("Echo: " + message);
            }

            // 5️⃣ Close connections
            in.close();
            out.close();
            socket.close();
            serverSocket.close();
            System.out.println("Server closed.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
