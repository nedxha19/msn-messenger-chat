package msnchat.client;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import msnchat.common.Protocol;
import java.io.IOException;
import javafx.application.Platform;
import javafx.geometry.Insets;

public class LoginView extends VBox {
    private final ChatApplication application;
    private final TextField nameField = new TextField();
    private final TextField hostField = new TextField("localhost");
    private final Button loginButton = new Button("Anmelden");
    private final Label errorLabel = new Label();

    public LoginView(ChatApplication application) {
        super(10.0);
        this.application = application;
        setPadding(new Insets(20));
        setPrefWidth(300);
        nameField.setPromptText("Name");
        hostField.setPromptText("Server");
        loginButton.setOnAction(e -> login());
        getChildren().addAll(new Label("MSN Messenger Chat"), nameField, hostField, loginButton, errorLabel);
    }

    private void login() {
        String name = nameField.getText();
        String host = hostField.getText();
        errorLabel.setText("");
        Runnable runnable = () -> {
            try {
                ChatClient client = new ChatClient(host);
                client.send(Protocol.LOGIN + Protocol.SEPARATOR + name);
                String answer = client.readLine();
                Platform.runLater(() -> handleAnswer(client, name, answer));
            } catch (IOException e) {
                Platform.runLater(() -> errorLabel.setText("Server nicht erreichbar"));
            }
        };
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();
    }

    private void handleAnswer(ChatClient client, String name, String answer) {
        if (Protocol.LOGIN_OK.equals(answer)) {
            application.showChat(client, name);
            return;
        }
        if (answer == null) {
            errorLabel.setText("Der Server hat die Verbindung beendet");
        } else {
            errorLabel.setText(Protocol.split(answer, 2).get(1));
        }
        client.close();
    }
}