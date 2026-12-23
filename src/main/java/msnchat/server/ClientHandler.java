package msnchat.server;

import msnchat.common.Protocol;
import msnchat.common.ProtocolException;
import msnchat.common.SystemMessage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.List;

class ClientHandler implements Runnable {
    private final Socket socket;
    private final ChatServer server;
    private BufferedWriter out;
    private String name;
    private String status = Protocol.STATUS_AVAILABLE;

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

    String getStatus() {
        return status;
    }

    void setStatus(String status) {
        this.status = status;
    }

    synchronized void send(String line) {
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
            if (login(in)) {
                String line;
                while ((line = in.readLine()) != null) {
                    try {
                        handle(line);
                    } catch (ProtocolException e) {
                        send(new SystemMessage(e.getMessage()).toProtocolLine());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Connection to " + name + " lost");
        } finally {
            server.logout(this);
        }
    }

    private boolean login(BufferedReader in) throws IOException {
        String line = in.readLine();
        if (line == null) {
            return false;
        }
        List<String> parts = Protocol.split(line, 2);
        try {
            if (!parts.get(0).equals(Protocol.LOGIN) || !isValidName(parts)) {
                throw new ProtocolException("Ungültiger Login: " + line);
            }
            server.login(this, parts.get(1));
            return true;
        } catch (ProtocolException | NameTakenException e) {
            send(Protocol.LOGIN_FAILED + Protocol.SEPARATOR + e.getMessage());
            return false;
        }
    }

    private boolean isValidName(List<String> parts) {
        return parts.size() == 2 && !parts.get(1).isEmpty() && parts.get(1).indexOf(' ') < 0;
    }

    private void handle(String line) throws ProtocolException {
        List<String> parts = Protocol.split(line, 3);
        String type = parts.get(0);
        if (type.equals(Protocol.MESSAGE) && parts.size() == 3) {
            server.forward(this, parts.get(1), parts.get(2));
        } else if (type.equals(Protocol.STATUS) && parts.size() == 2) {
            server.changeStatus(this, parts.get(1));
        } else {
            throw new ProtocolException("Ungültige Zeile: " + line);
        }
    }
}