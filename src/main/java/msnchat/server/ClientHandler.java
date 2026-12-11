package msnchat.server;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final ChatServer server;
    private BufferedWriter out;
    private String name;

    ClientHandler(Socket socket, ChatServer server) {
        this.socket = socket;
        this.server = server;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    void send(String line) {
        try {
            out.write(line + "\n");
            out.flush();
        } catch (IOException e) {
            System.out.println("Sending to " + name + " failed");
        }
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()))) {
            out = writer;
            String line;
            while ((line = in.readLine()) != null) {
            }
        } catch (IOException e) {
            System.out.println("Connection to " + name + " lost");
        }
    }
}
