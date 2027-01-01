package at.ac.hcw;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.google.gson.*;
import java.util.UUID;
import java.io.IOError;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.scene.text.Font;

public class App extends Application {
    public static final String TITLE = "Offline Chat-Tool";

    @Override
    public void start(Stage stage) throws IOException {
        ResourceBundle bundle = ResourceBundle.getBundle("at.ac.hcw.lang");
        Font.loadFont(App.class.getResourceAsStream("DMSans-Regular.ttf"), 14);
        Font.loadFont(App.class.getResourceAsStream("DMSans-Bold.ttf"), 14);
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("main-view.fxml"), bundle);
        Scene scene = new Scene(fxmlLoader.load(), 1280, 720);
        stage.setTitle(TITLE);
        stage.setScene(scene);
        stage.show();


        // --- Test Code ---

        //test code elias
        // Server server = new Server(3000);
        // Thread serverThread = new Thread(server::start);
        // serverThread.setDaemon(true);
        // serverThread.start();
 
        //test code menna
        // Client client = new Client("0.0.0.0", 3000, "kenzi");
        // client.send();
        
        // Thread clientThread = new Thread(client::send);
        // clientThread.setDaemon(true);
        // clientThread.start();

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
