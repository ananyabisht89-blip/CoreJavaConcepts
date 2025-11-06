// TCP Server and Client in One File
// Name: Ananya Bisht

import java.io.*;
import java.net.*;

public class Main {

    // Inner class for Server
    static class TCPServer extends Thread {
        public void run() {
            try (ServerSocket ss = new ServerSocket(6666)) {
                System.out.println("Server started. Waiting for client...");
                Socket s = ss.accept();

                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter out = new PrintWriter(s.getOutputStream(), true);

                String msg = in.readLine();
                System.out.println("Server received: " + msg);

                out.println(msg.toUpperCase());

                s.close();
                ss.close();
                System.out.println("Server closed connection.");
            } catch (Exception e) {
                System.out.println("Server Error: " + e);
            }
        }
    }

    // Inner class for Client
    static class TCPClient extends Thread {
        public void run() {
            try {
                // Give the server a moment to start
                Thread.sleep(500);

                Socket s = new Socket("localhost", 6666);
                PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));

                String message = "Hello from Ananya Bisht";
                out.println(message);
                System.out.println("Client sent: " + message);

                String response = in.readLine();
                System.out.println("Client received: " + response);

                s.close();
            } catch (Exception e) {
                System.out.println("Client Error: " + e);
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        System.out.println("TCP Server–Client Example by: Ananya Bisht\n");

        TCPServer server = new TCPServer();
        TCPClient client = new TCPClient();

        // Start both threads
        server.start();
        client.start();
    }
}
