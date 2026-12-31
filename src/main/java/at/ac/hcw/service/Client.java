package at.ac.hcw.service;

import java.util.Scanner;
import java.net.Socket;
import java.io.IOException;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class Client {
    private String host;
    private int port;
    private DataInputStream dataInputStream;
    private DataOutputStream dataOutputStream;
    
    Client(String host, int port, String username) {
        this.host = host;
        this.port = port;
    }

    public void send() {
        try (Socket socket = new Socket(this.host, this.port)) {
            Scanner scanner = new Scanner(System.in);

            this.dataInputStream = new DataInputStream(socket.getInputStream());
            this.dataOutputStream = new DataOutputStream(socket.getOutputStream());

            while (true) {
                System.out.print("Eingabe: ");
                String input = scanner.next();
                this.dataOutputStream.writeUTF(input);
                this.dataInputStream.readUTF(); // wait for the server's confirmation before prompting again
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        //Platzhalter


    }


    /*public void readMessage(){
        
    }
    public void sendMessage(){

    }
    */
}
