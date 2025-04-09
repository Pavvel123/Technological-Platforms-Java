package app.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

import app.entity.Employee;
import app.generators.EmployeeGenerator;
import app.server.Client.InputHandler;

public class Client implements Runnable {
    private static final int PORT = 1234; // Server port to connect to
    private Socket clientSocket; // Socket for connection with server
    private BufferedReader in; // To receive data from the server
    private PrintWriter out; // To send data to the server
    private boolean done; // Flag to control shutdown

    @Override
    public void run() {
        try {
            // Connect to the server on localhost at specified PORT
            clientSocket = new Socket("127.0.0.1", PORT);

            // Create output and input streams
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            // Start a separate thread to handle user input (typing)
            InputHandler handler = new InputHandler();
            Thread t = new Thread(handler);
            t.start();

            // Main loop to listen for messages from the server and print them
            String inMessage;
            while ((inMessage = in.readLine()) != null) {
                int ident;
                int arg;
                String[] s = inMessage.split(" ");
                ident = Integer.parseInt(s[0]);
                arg = Integer.parseInt(s[1]);
                String response = handleRequest(ident, arg);
                out.println(response);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void shutDown() {
        done = true;
        try {

            in.close();
            out.close();
            if (!clientSocket.isClosed()) {
                clientSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String handleRequest(Integer ident, Integer arg) {
        switch (ident) {
            case 1:
                ArrayList<Employee> employees = new ArrayList<Employee>();
                for (int count = 0; count < arg; count++) {
                    Employee employee = EmployeeGenerator.generateEmployee();
                    employees.add(employee);
                }
                return employees.toString();
            case 6:
                shutDown();
                return "Shutted down";
            default:
                return "Bad task identifier";
        }

    }

    // This inner class handles user input from the terminal
    class InputHandler implements Runnable {

        @Override
        public void run() {
            try {

                // Read message from user
                BufferedReader inReader = new BufferedReader(new InputStreamReader(System.in));
                while (!done) {
                    String message = inReader.readLine();
                    out.println(message);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }

    public static void main(String[] args) {
        Client client = new Client();
        client.run();
    }
}
