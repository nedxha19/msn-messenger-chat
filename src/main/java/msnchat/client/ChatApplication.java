package msnchat.client;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ChatApplication extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("MSN Messenger Chat");
        primaryStage.setScene(new Scene(new Label("MSN Messenger Chat"), 300, 100));
        primaryStage.show();
    }
}
