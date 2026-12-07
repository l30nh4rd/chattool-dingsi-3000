package at.ac.hcw;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import com.google.gson.*;
import java.util.UUID;
import java.util.ArrayList;
import java.util.List;

public class App extends Application {
    public static final String TITLE = "chattoo-dingsi-3000";

    @Override
    public void start(Stage stage) {
        var root = new StackPane(new Label("Hello, JavaFX!"));
        stage.setTitle(TITLE);
        stage.setScene(new Scene(root, 640, 480));
        stage.show();

        //test code elias
        Server server = new Server(3000);
        Thread serverThread = new Thread(server::start);
        serverThread.setDaemon(true);
        serverThread.start();
 
        //test code menna
        Client client = new Client("0.0.0.0", 3000, "kenzi");
        Thread clientThread = new Thread(client::send);
        clientThread.setDaemon(true);
        clientThread.start();






        // <Leo Test Code>

        /*
        // Attachments for the message
        List<Attachment> attachments = new ArrayList<>();
        attachments.add(new Attachment(UUID.randomUUID(), "testfile.txt", 200));

        // Create a message
        Message msg = new Message("Leo", "Hello from Leo", attachments);

        // Convert the message to a JSON string
        Gson gson = new Gson();
        String json = gson.toJson(msg);

        System.out.println(json);


        Message restored = gson.fromJson(json, Message.class);
        System.out.println(restored.getText());
        */
        // </ Leo Test Code>

    }
}
