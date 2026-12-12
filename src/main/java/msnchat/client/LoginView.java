package msnchat.client;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
public class LoginView extends VBox {
    private final ChatApplication application;
    private final TextField nameField = new TextField();
    private final TextField hostField = new TextField("localhost");
    private final Button loginButton = new Button("Anmelden");
    private final Label errorLabel = new Label();

    public LoginView(ChatApplication application) {
        this.application = application;
        getChildren().addAll(nameField, hostField, loginButton, errorLabel);
    }
}