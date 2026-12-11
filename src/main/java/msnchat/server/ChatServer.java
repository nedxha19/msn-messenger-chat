package msnchat.server;

import msnchat.common.Protocol;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    public static void main(String[] args) {
        new ChatServer().run();
    }

    private void run() {
        try (ServerSocket serverSocket = new ServerSocket(Protocol.PORT)) {
            System.out.println("Server started at " + Protocol.PORT);
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected");
            }
        } catch (IOException e) {
            System.out.println("Server could not be started at " + Protocol.PORT);
        }
    }
}
