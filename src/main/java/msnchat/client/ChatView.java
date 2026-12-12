package msnchat.client;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
public class ChatView extends BorderPane {
    private final ChatClient client;
    private final ObservableList<String> users = FXCollections.observableArrayList();
    private final ObservableList<String> messages = FXCollections.observableArrayList();
    private final ListView<String> usersView = new ListView<>();
    private final ListView<String> messagesView = new ListView<>();
    private final TextField messageField = new TextField();
    private final Button sendButton = new Button("Senden");

    public ChatView(ChatClient client) {
        this.client = client; usersView.setItems(users);
        messagesView.setItems(messages); setLeft(usersView);
        setCenter(messagesView);
        setBottom(new HBox(messageField, sendButton));
    }
}