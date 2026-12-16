package msnchat.client;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ChatApplication extends Application {
    private Stage stage;
    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("MSN Messenger Chat");
        stage.setScene(new Scene(new LoginView(this)));
        stage.show();
    }
    void showChat(ChatClient client, String name) {
        stage.setTitle("MSN Messenger Chat - " + name);
        stage.setScene(new Scene(new ChatView(client, name), 700, 450));
    }
}
