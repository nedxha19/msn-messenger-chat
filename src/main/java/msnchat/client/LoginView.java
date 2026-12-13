package msnchat.client;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import msnchat.common.Protocol;
import java.io.IOException;

public class LoginView extends VBox {
    private final ChatApplication application;
    private final TextField nameField = new TextField();
    private final TextField hostField = new TextField("localhost");
    private final Button loginButton = new Button("Anmelden");
    private final Label errorLabel = new Label();
    public LoginView(ChatApplication application) {
        this.application = application;
        loginButton.setOnAction(e -> login());
        getChildren().addAll(nameField, hostField, loginButton, errorLabel);
    }    private void login() {
        String name = nameField.getText();
        String host = hostField.getText();
        try {
            ChatClient client = new ChatClient(host);
            client.send(Protocol.LOGIN + Protocol.SEPARATOR + name);
            String answer = client.readLine();
            handleAnswer(client, answer);
        } catch (IOException e) {
            errorLabel.setText("Server nicht erreichbar");
        }
    }
    private void handleAnswer(ChatClient client, String answer) {
        if (Protocol.LOGIN_OK.equals(answer)) {
            application.showChat(client);
            return;
        }
        errorLabel.setText(Protocol.split(answer, 2).get(1));
        client.close();
    }
}