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
    
    Client(String host, int port, String username) {
        this.host = host;
        this.port = port;
    }
    public void connect() throws IOException{
        this.socket = new Socket(this.host, this.port);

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
        try{
            if(this.dataOutputStream != null) {
            this.dataOutputStream.close();
        }
        if (this.dataInputStream != null) {
            this.dataInputStream.close();
        }
        if (this.socket != null) {
            this.socket.close();
        }
        }catch (IOException e){
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }


    /*public void readMessage(){
    }
    public void sendMessage(){
    }
    */
}
