package app.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import org.javatuples.Pair;

public class ClientHandler implements Runnable {

    // Client Socket
    private Socket clientSocket;
    // Input and Output data
    private BufferedReader in;
    private PrintWriter out;
    // References to the server
    private Server server;

    public ClientHandler(Socket socket, Server server) {
        this.clientSocket = socket;
        this.server = server;
    }

    @Override
    public void run() {

        try {
            // Creating Input and Output
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String input3 = "";
            Pair<Integer, Integer> input;
            // Sending meesages
            while ((input = server.popTask()) != null || (input3 = in.readLine()) != null) {

                if (input != null) {
                    String input2 = input.getValue0() + " " + input.getValue1();
                    // Sending Masseage
                    String message = getTimestamp() + " Server to client [" + clientSocket.getInetAddress() + "]: "
                            + input2;
                    // Getting it on server
                    System.out.println(message);
                    this.sendMessage(input.getValue0(), input.getValue1());
                }
                if (input3 != null) {
                    System.out.println(in.readLine());
                }
            }

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

    public void sendMessage(Integer ident, Integer arg) {
        out.println(ident.toString() + " " + arg.toString());
    }

    private String getTimestamp() {
        return "[" + java.time.LocalTime.now().withNano(0) + "]";
    }

    // Function sending meesage to all clients
    /*
     * private void broadcast(String message) {
     * for (ClientHandler client : server.getClients()) {
     * if (client != this) {
     * client.sendMessage(message);
     * }
     * }
     * }
     */

}
