package at.ac.hcw.service;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Client {
    private Socket socket;
    private String host;
    private int port;
    private DataInputStream dataInputStream;
    private DataOutputStream dataOutputStream;

    public void connect(String host, int port) throws IOException {
        this.socket = new Socket(host, port);

        this.dataInputStream = new DataInputStream(this.socket.getInputStream());
        this.dataOutputStream = new DataOutputStream(this.socket.getOutputStream());
    }

    public void send(String message) {
        try {
            this.dataOutputStream.writeUTF(message);
            this.dataOutputStream.flush(); // Puffer direkt leeren

            String response = this.dataInputStream.readUTF();
            System.out.println("Server: " + response);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //Platzhalter
    }

    public void disconnect() {
        if (this.socket != null) {
            try {
                this.socket.close();
            } catch (IOException e) {
                System.out.println("Error closing socket: " + e.getMessage());
            }
        }
    }

    /*public void readMessage(){
    }
    public void sendMessage(){
    }
     */
}
