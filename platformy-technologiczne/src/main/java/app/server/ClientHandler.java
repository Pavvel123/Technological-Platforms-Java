package app.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable{

    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    private Server server;


    public ClientHandler(Socket socket, Server server) {
        this.clientSocket = socket;
        this.server = server;
    }
    
    @Override
    public void run(){

        try{

            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String input;
            while ((input = in.readLine()) != null) {
                String message = getTimestamp() + " Klient [" + clientSocket.getInetAddress() + "]: " + input;
                System.out.println(message);
                broadcast(message);
            }

        }catch( IOException e){

            e.printStackTrace();

        }

    }

    public void sendMessage(String meesage){
        out.println(meesage);
    }

    private String getTimestamp() {
        return "[" + java.time.LocalTime.now().withNano(0) + "]";
    }

    private void broadcast(String message) {
        for (ClientHandler client : server.getClients()) {
            if (client != this) {
                client.sendMessage(message);
            }
        }
    }
    
}
