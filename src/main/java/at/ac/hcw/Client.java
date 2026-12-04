package at.ac.hcw;

import java.util.Scanner;
import java.net.Socket;
import java.io.IOException;

public class Client {
    private String ip;
    private int port;
    
    Client(String ip, int port, String username) {
        this.ip = ip;
        this.port = port;
    }
    public Socket connect() throws IOException {
        return new Socket(ip, port); //baut TCP verbindung auf 
    }
    public void readMessage(){
        
    }
    public void sendMessage(){

    }
}
