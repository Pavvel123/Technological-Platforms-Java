package app.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import app.runnable.ClientHandler;

public class Server {
    private static int PORT = 12345;


    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(PORT)){

            System.out.println("Serwer looking on port " + PORT);
            while (true) {
                Socket clienSocket = serverSocket.accept();
                new Thread(new ClientHandler(clienSocket)).start();
            }

        }catch (IOException e) {
            
            e.printStackTrace();

        }
    }
}
