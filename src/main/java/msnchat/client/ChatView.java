package msnchat.client;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import msnchat.common.Message;
import msnchat.common.Protocol;
import msnchat.common.ProtocolException;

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
        this.client = client;
        usersView.setItems(users);
        messagesView.setItems(messages);
        messageField.setPromptText("Nachricht");
        messageField.setPrefWidth(500);
        sendButton.setOnAction(e -> send());
        messageField.setOnAction(e -> send());
        setLeft(usersView);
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
        } else {
            showMessage(line);
        }
    }

    private void showMessage(String line) {
        try {
            messages.add(Message.fromProtocolLine(line).toString());
        } catch (ProtocolException e) {
            messages.add(e.getMessage());
        }
    }

    private void send() {
        String receiver = usersView.getSelectionModel().getSelectedItem();
        String text = messageField.getText();
        if (receiver == null || text.isEmpty()) {
            return;
        }
        try {
            client.send(Protocol.MESSAGE + Protocol.SEPARATOR + receiver + Protocol.SEPARATOR + text);
            messageField.clear();
        } catch (IOException e) {
            messages.add("Senden fehlgeschlagen");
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