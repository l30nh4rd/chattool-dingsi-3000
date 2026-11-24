package at.ac.hcw;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import at.ac.hcw.Message;
import com.google.gson.*;

public class App extends Application {
    public static final String TITLE = "chattoo-dingsi-3000";

    @Override
    public void start(Stage stage) {
        var root = new StackPane(new Label("Hello, JavaFX!"));
        stage.setTitle(TITLE);
        stage.setScene(new Scene(root, 640, 480));
        stage.show();


        // <Leo Test Code>
        Message msg = new Message();
        Gson gson = new Gson();

        String json = gson.toJson(msg);
        System.out.print(json);
        // </ Leo Test Code>

    }
}
