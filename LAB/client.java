import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) {
        try {
            // 1️⃣ Connect to server
            Socket socket = new Socket("localhost", 4230);
            System.out.println("Connected to server.");

            // 2️⃣ Create input/output streams
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in)); // keyboard input
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())); // server input
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true); // output to server

            String message;
            System.out.println("Enter message (type 'exit' to quit):");

            // 3️⃣ Chat loop
            while (true) {
                System.out.print("> ");
                message = userInput.readLine(); // read from keyboard

                out.println(message); // send to server

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Disconnected from server.");
                    break; // stop loop
                }

                // 4️⃣ Read server response
                String response = in.readLine();
                System.out.println(response);
            }

            // 5️⃣ Close all connections
            in.close();
            out.close();
            userInput.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
