package msnchat.server;

import msnchat.common.Protocol;
import msnchat.common.SystemMessage;
import msnchat.common.TextMessage;


import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ChatServer {
    private final List<ClientHandler> clients = new ArrayList<>();
    private final ServerLog log = new ServerLog("server.log");

    public static void main(String[] args) {
        new ChatServer().run();
    }

    private void run() {
        try (ServerSocket serverSocket = new ServerSocket(Protocol.PORT)) {
            System.out.println("Server started at " + Protocol.PORT);
            log.write(new SystemMessage("Server gestartet auf Port " + Protocol.PORT).toString());
            while (true) {
                Socket socket = serverSocket.accept();
                new Thread(new ClientHandler(socket, this)).start();
            }
        } catch (IOException e) {
            System.out.println("Server could not be started at " + Protocol.PORT);
        }
    }

    synchronized void login(ClientHandler handler, String name) throws NameTakenException {
        if (find(name) != null) {
            throw new NameTakenException(name);
        }
        handler.setName(name);
        clients.add(handler);
        handler.send(Protocol.LOGIN_OK);
        sendUserList();
        announce(name + " ist online");
    }

    synchronized void logout(ClientHandler handler) {
        if (clients.remove(handler)) {
            sendUserList();
            announce(handler.getName() + " ist offline");
        }
    }

    synchronized void changeStatus(ClientHandler handler, String status) {
        handler.setStatus(status);
        broadcast(statusLine(handler));
    }

    synchronized void forward(ClientHandler sender, String receiverName, String text) {
        ClientHandler receiver = find(receiverName);
        if (receiver == null) {
            sender.send(new SystemMessage(receiverName + " ist nicht online").toProtocolLine());
            return;
        }
        TextMessage message = new TextMessage(sender.getName(), receiverName, text);
        log.write(message.toString());
        receiver.send(message.toProtocolLine());
        if (receiver != sender) {
            sender.send(message.toProtocolLine());
        }
    }


    private ClientHandler find(String name) {
        for (ClientHandler client : clients) {
            if (client.getName().equals(name)) {
                return client;
            }
        }
        return null;
    }

    private void sendUserList() {
        String line = Protocol.USERS;
        for (ClientHandler client : clients) {
            line += Protocol.SEPARATOR + client.getName();
        }
        broadcast(line);
        for (ClientHandler client : new ArrayList<>(clients)) {
            broadcast(statusLine(client));
        }
    }

    private String statusLine(ClientHandler client) {
        return Protocol.STATUS + Protocol.SEPARATOR + client.getName() + Protocol.SEPARATOR + client.getStatus();
    }

    private void announce(String text) {
        SystemMessage message = new SystemMessage(text);
        log.write(message.toString());
        broadcast(message.toProtocolLine());
    }

    private void broadcast(String line) {
        for (ClientHandler client : new ArrayList<>(clients)) {
            client.send(line);
        }
    }
}
