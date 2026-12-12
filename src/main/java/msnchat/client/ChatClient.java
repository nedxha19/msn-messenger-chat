package msnchat.client;
import msnchat.common.Protocol;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class ChatClient {
    private final Socket socket;
    private final BufferedReader in;
    private final BufferedWriter out;
    public ChatClient(String host) throws IOException {
        socket = new Socket(host, Protocol.PORT);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
    }
    public void send(String line) throws IOException {
        out.write(line + "\n");
        out.flush();
    }
    public String readLine() throws IOException {
        return in.readLine();
    }
    public void close() {
        try {
            socket.close();
        } catch (IOException e) {
            System.out.println("Closing the connection failed");
        }
    }
}