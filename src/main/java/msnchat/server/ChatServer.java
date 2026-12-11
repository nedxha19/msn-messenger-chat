package msnchat.server;

import msnchat.common.Protocol;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ChatServer {
    private final List<ClientHandler> clients = new ArrayList<>();

    public static void main(String[] args) {
        new ChatServer().run();
    }

    private void run() {
        try (ServerSocket serverSocket = new ServerSocket(Protocol.PORT)) {
            System.out.println("Server started at " + Protocol.PORT);
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected");
                new Thread(new ClientHandler(socket, this)).start();
            }
        } catch (IOException e) {
            System.out.println("Server could not be started at " + Protocol.PORT);
        }
    }

    void login(ClientHandler handler, String name) throws NameTakenException {
        if (find(name) != null) {
            throw new NameTakenException(name);
        }
        handler.setName(name);
        clients.add(handler);
        handler.send(Protocol.LOGIN_OK);
    }

    void logout(ClientHandler handler) {
        clients.remove(handler);
    }

    private ClientHandler find(String name) {
        for (ClientHandler client : clients) {
            if (client.getName().equals(name)) {
                return client;
            }
        }
        return null;
    }
}
