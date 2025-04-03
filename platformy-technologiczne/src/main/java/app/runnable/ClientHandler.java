package app.runnable;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable{

    private Socket clientSocket;

    public ClientHandler(Socket socket){
        this.clientSocket = socket;
    }
    
    @Override
    public void run(){

        try(
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
        ){

            out.println("Welcome on server!");
            String received;
            while ((received = in.readLine()) != null) {
                System.out.println("Recieved: " + received);
                out.println("Server received: " + received);
            }

        }catch(IOException e){

            e.printStackTrace();

        }

    }
}
