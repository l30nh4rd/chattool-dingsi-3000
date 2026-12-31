package at.ac.hcw.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.shape.Circle;
import javafx.scene.control.TextArea;

public class MainController implements Initializable {

    // FXML Element definition

    @FXML
    private TextField settingsUsernameField;

    @FXML
    private TextField settingsServerField;

    @FXML
    private TextField settingsPortField;

    @FXML
    private Button settingsConnectButton;

    @FXML
    private Circle serverStatusIndicator;

    @FXML
    private TextField serverAddressField;

    @FXML
    private TextField serverPortField;

    @FXML
    private Button serverStartButton;

    @FXML
    private Button serverStopButton;

    @FXML
    private Button chatAttachmentButton;

    @FXML
    private Button chatSendButton;

    @FXML
    private TextArea chatInputArea;


    // FXML Event Methods

    @FXML
    void settingsConnectButtonClicked() {
        String username = settingsUsernameField.getText();
    }

    @FXML
    void serverStartButtonClicked() {

    }

    @FXML
    void serverStopButtonClicked() {

    }

    @FXML
    void chatAttachmentButtonClicked() {

    }

    @FXML
    void chatSendButtonClicked() {

    }


    // Initialization

    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        // Hint: initialize() will be called when the associated FXML has been completely loaded.
    }
}
