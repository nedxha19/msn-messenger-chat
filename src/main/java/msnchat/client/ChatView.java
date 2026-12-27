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
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import java.util.ArrayList;

import java.io.IOException;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

class ChatView extends BorderPane {
    private final ChatClient client;
    private final ChatHistory history;
    private final ObservableList<String> users = FXCollections.observableArrayList();
    private final ObservableList<String> messages = FXCollections.observableArrayList();
    private final List<String> onlineNames = new ArrayList<>();
    private final Map<String, String> statuses = new HashMap<>();
    private final ListView<String> usersView = new ListView<>();
    private final ListView<String> messagesView = new ListView<>();
    private final TextField filterField = new TextField();
    private final TextField messageField = new TextField();
    private final Button sendButton = new Button("Senden");
    private final Button statusButton = new Button(Protocol.STATUS_AVAILABLE);

    ChatView(ChatClient client, String name) {
        this.client = client;
        history = new ChatHistory(name);
        usersView.setItems(users);
        messagesView.setItems(messages);
        filterField.setPromptText("Suchen");
        filterField.setOnAction(e -> showFilteredUsers());
        messageField.setPromptText("Nachricht");
        messageField.setPrefWidth(500);
        statusButton.setOnAction(e -> changeStatus());
        sendButton.setOnAction(e -> send());
        messageField.setOnAction(e -> send());
        VBox usersBox = new VBox(10.0, new Label("Online"), filterField, usersView, statusButton);        HBox inputBox = new HBox(10.0, messageField, sendButton);
        setPadding(new Insets(10));
        setLeft(usersBox);
        setCenter(messagesView);
        setBottom(inputBox);
        setMargin(usersBox, new Insets(0, 10, 0, 0));
        setMargin(inputBox, new Insets(10, 0, 0, 0));
         loadHistory();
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
        } else if (type.equals(Protocol.STATUS)) {
            showStatus(line);
        } else {
            showMessage(line);
            if (type.equals(Protocol.MESSAGE)) {
                history.save(line);
            }
        }
    }
    private void loadHistory() {
        for (String line : history.load()) {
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
        String receiver = selectedName();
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
        List<String> parts = Protocol.split(line, Protocol.NO_LIMIT);
        onlineNames.clear();
        for (int i = 1; i < parts.size(); i++) {
            onlineNames.add(parts.get(i));
        }
        showFilteredUsers();
    }
    private void showStatus(String line) {
        List<String> parts = Protocol.split(line, 3);
        statuses.put(parts.get(1), parts.get(2));
        showFilteredUsers();
    }

    private void showFilteredUsers() {
        String selected = selectedName();
        String filter = filterField.getText().toLowerCase();
        users.clear();
        for (String name : onlineNames) {
            if (name.toLowerCase().indexOf(filter) >= 0) {
                users.add(name + " (" + statusOf(name) + ")");
            }
        }
        selectUser(selected);
    }
    private String statusOf(String name) {
        String status = statuses.get(name);
        if (status == null) {
            return Protocol.STATUS_AVAILABLE;
        }
        return status;
    }

    private String nameOf(String item) {
        return item.substring(0, item.indexOf(' '));
    }
    private String selectedName() {
        String item = usersView.getSelectionModel().getSelectedItem();
        if (item == null) {
            return null;
        }
        return nameOf(item);
    }
    private void selectUser(String name) {
        for (String item : users) {
            if (nameOf(item).equals(name)) {
                usersView.getSelectionModel().select(item);
            }
        }
    }
    private void changeStatus() {
        String status = Protocol.STATUS_AVAILABLE.equals(statusButton.getText()) ? Protocol.STATUS_BUSY : Protocol.STATUS_AVAILABLE;
        try {
            client.send(Protocol.STATUS + Protocol.SEPARATOR + status);
            statusButton.setText(status);
        } catch (IOException e) {
            messages.add("Status konnte nicht gesendet werden");
        }
    }
}