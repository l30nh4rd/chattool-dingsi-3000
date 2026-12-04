package at.ac.hcw;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
 

public class Server {
    private final int  port;
    // Constructor
    public Server(int port) {
        this.port = port;
    }
    public boolean start(){
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            Socket socket = serverSocket.accept();
            return true;
        } catch (IOException e) {
            System.out.println("Fehler beim Starten: " + e.getMessage());
            return false;
        }
    }
}