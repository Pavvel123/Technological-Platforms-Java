package app.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.print.DocFlavor.STRING;

import org.javatuples.Pair;

public class Server implements Runnable{
    // Server Port
    private static int PORT = 1234;
    // Server socet
    private ServerSocket server;
    // End program flag
    private boolean done;
    // Threds for execiuting clients
    private ExecutorService pool;
    // List of Clients on server
    private static List<ClientHandler> clients = new CopyOnWriteArrayList<>();

    // List of task
    
    private Queue<Pair<Integer,Integer>> taskList = new LinkedList<>();;

    public Server(){
        done = false;
    }

    @Override
    public void run(){
        try {
            // Creating Server socket
            server = new ServerSocket(PORT);
            // Thread pool
            pool = Executors.newCachedThreadPool();
            
            log("Serwer nasłuchuje na porcie " + PORT);

            while (!done) {
                // Accept new Clients
                Socket clientSocket = server.accept();
                log("Nowe połączenie: " + clientSocket.getInetAddress());

                ClientHandler handler = new ClientHandler(clientSocket, this);
                // Adding handler 
                clients.add(handler);

                // Using handler in new thread
                pool.execute(handler);
            }

        }catch (IOException e) {
            
            e.printStackTrace();

        }
    }

    // Shout Down serwer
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

    

    private void log(String msg) {
        System.out.println("[" + java.time.LocalTime.now().withNano(0) + "] " + msg);
    }

    public List<ClientHandler> getClients() {
        return clients;
    }

    public void addTask(int numberTOGenerate, int taskToAdd){
        Pair<Integer, Integer> toAdd = new Pair<Integer, Integer>(numberTOGenerate, taskToAdd);
        taskList.add(toAdd);
    }

    public Pair<Integer,Integer> popTask(){
        return taskList.poll();
    }

    public static void main(String[] args) {
        Server server = new Server();
        server.addTask(100, 1);

        // CTRLC + C exiting from program
        Runtime.getRuntime().addShutdownHook(new Thread(server::shutDown));

        server.run();
    }

}
