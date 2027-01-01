package at.ac.hcw.service;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Client {
    private Socket socket;
    private DataInputStream dataInputStream;
    private DataOutputStream dataOutputStream;

    public void connect(String host, int port) throws IOException {
        this.socket = new Socket(host, port);

        this.dataInputStream = new DataInputStream(this.socket.getInputStream());
        this.dataOutputStream = new DataOutputStream(this.socket.getOutputStream());

        Thread readerThread = new Thread(this::readMessages);
        readerThread.setDaemon(true);
        readerThread.start();
    }

    private void readMessages() {
        try {
            while (true) {
                System.out.println("Server: " + this.dataInputStream.readUTF());
            }
        } catch (IOException e) {
            System.out.println("Stopped reading");
        }
    }

    public void send(String message) {
        try {
            this.dataOutputStream.writeUTF(message);
            this.dataOutputStream.flush(); // Puffer direkt leeren

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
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
}
