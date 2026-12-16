package msnchat.client;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ChatHistory {
    private final File file;
    public ChatHistory(String user) {
        file = new File("history_" + user + ".csv");
    }
    public void save(String line) {
        System.out.println("Gespeichert: " + line);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writer.write(line + "\n");
        } catch (IOException e) {
            System.out.println("Saving " + file + " failed");
        }
    }
}