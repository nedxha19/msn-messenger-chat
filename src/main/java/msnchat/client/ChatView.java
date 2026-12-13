package msnchat.client;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.application.Platform;
import msnchat.common.Protocol;
import java.io.IOException;
import java.util.List;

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
        startReceiving();
    }

    private void startReceiving() {
        Runnable runnable = () -> {
            try {
                String line;
                while ((line = client.readLine()) != null) {
                    String received = line;
                    Platform.runLater(() -> handle(received));
                }
            } catch (IOException e) {
                System.out.println("Connection to the server lost");
            }
        };
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();
    }

    private void handle(String line) {
        String type = Protocol.split(line, 2).get(0);
        if (type.equals(Protocol.USERS)) {
            showUsers(line);
        }
    }

    private void showUsers(String line) {
        String selected = usersView.getSelectionModel().getSelectedItem();
        List<String> parts = Protocol.split(line, Protocol.NO_LIMIT);
        users.clear();
        for (int i = 1; i < parts.size(); i++) {
            users.add(parts.get(i));
        }
        usersView.getSelectionModel().select(selected);
    }
}