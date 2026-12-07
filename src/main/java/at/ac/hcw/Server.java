package at.ac.hcw;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
 

public class Server {
    private final int port;
    private DataInputStream dataInputStream;
    private DataOutputStream dataOutputStream;

    // Constructor
    public Server(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            Socket socket = serverSocket.accept();
            System.out.println("Listening on port: " + port);
            this.dataInputStream = new DataInputStream(socket.getInputStream());
            this.dataOutputStream = new DataOutputStream(socket.getOutputStream());
        } catch (Exception e) {
            System.out.println("Error at startup: " + e.getMessage());
            return;
        }
        
        // Platzhalter
        try {
            while (true) {
                this.dataInputStream.readUTF(); 
                //String input = this.dataInputStream.readUTF();
                //System.out.println(input);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }

    }
}
