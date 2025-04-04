package app.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client implements Runnable{
    private static int PORT = 1234;
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    private boolean done;


    @Override
    public void run() {
        try{
            
            clientSocket = new Socket("127.0.0.1", PORT);
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in  = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            InputHandler handler = new InputHandler();
            Thread t = new Thread(handler);
            t.start();

            String inMessage;
            while ((inMessage = in.readLine()) != null) {
                System.out.println(inMessage);
            }
        }catch( IOException e){
            e.printStackTrace();
        }
    }

    public void shutDown(){
        done = true;
        try{

            in.close();
            out.close();
            if(!clientSocket.isClosed()){
                clientSocket.close();
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
    
    class InputHandler implements Runnable{

        @Override
        public void run(){
            try{
    
                BufferedReader inReader =  new BufferedReader(new InputStreamReader(System.in));
                while(!done){
                    String message = inReader.readLine();
                    out.println(message);
                }
            }catch (IOException e){
                e.printStackTrace();
            }
        }
        
    }

    public static void main(String[] args) {
        Client client = new Client();
        client.run();
    }
}
