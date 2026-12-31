package at.ac.hcw;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private final int port;

    public Server(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started on port: " + port);
            while (true){
                ClientHandler client = new ClientHandler(serverSocket.accept());        //accept incoming client connection 
                        new Thread(client).start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
        private class ClientHandler implements Runnable { //handle client connection in aseparate thread
            private final Socket socket;
            private DataInputStream dataInputStream;
            private DataOutputStream dataOutputStream;

            ClientHandler(Socket socket) throws IOException {
                this.socket = socket; 
                this.dataInputStream = new DataInputStream(socket.getInputStream());  
                this.dataOutputStream = new DataOutputStream(socket.getOutputStream()); //input and output streams for the client socket 
            }

            @Override
            public void run() { 
                try(socket) {
                    while (true) {
                        String input = dataInputStream.readUTF(); 
                        System.out.println("Server received: " + input);
                        dataOutputStream.writeUTF("OK"); 
                    }
                } catch (IOException e) { 
                    System.out.println("Client disconnected ");
                   }
                }
            }
        }