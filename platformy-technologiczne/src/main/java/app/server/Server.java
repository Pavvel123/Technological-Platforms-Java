package app.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server implements Runnable{
    private static int PORT = 1234;
    private ServerSocket server;
    private boolean done;
    private ExecutorService pool;
    private static List<ClientHandler> clients = new CopyOnWriteArrayList<>();

    public Server(){
        done = false;
    }

    @Override
    public void run(){
        try {
            server = new ServerSocket(PORT);
            pool = Executors.newCachedThreadPool();
            
            log("Serwer nasłuchuje na porcie " + PORT);

            while (!done) {
                Socket clientSocket = server.accept();
                log("Nowe połączenie: " + clientSocket.getInetAddress());

                ClientHandler handler = new ClientHandler(clientSocket, this);
                clients.add(handler);
                pool.execute(handler);
            }

        }catch (IOException e) {
            
            e.printStackTrace();

        }
    }

    public void shutDown(){
        try{
            done = true;
            if (!server.isClosed()){
                server.close();
            }
        }catch(IOException e){
            e.printStackTrace();
        }
        
    }

    public static void main(String[] args) {
        Server server = new Server();
        server.run();
        System.out.println("dziala");
    }

    private void log(String msg) {
        System.out.println("[" + java.time.LocalTime.now().withNano(0) + "] " + msg);
    }

    public List<ClientHandler> getClients() {
        return clients;
    }

}
