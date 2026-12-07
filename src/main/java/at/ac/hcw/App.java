package at.ac.hcw;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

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
    }
}
