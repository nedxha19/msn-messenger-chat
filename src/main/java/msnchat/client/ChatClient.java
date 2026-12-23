package msnchat.client;
import msnchat.common.Protocol;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

class ChatClient {
    private final Socket socket;
    private final BufferedReader in;
    private final BufferedWriter out;
    ChatClient(String host) throws IOException {
        socket = new Socket(host, Protocol.PORT);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
    }
    void send(String line) throws IOException {
        out.write(line + "\n");
        out.flush();
    }
    String readLine() throws IOException {
        return in.readLine();
    }
    void close() {
        try {
            socket.close();
        } catch (IOException e) {
            System.out.println("Closing the connection failed");
        }
    }
}