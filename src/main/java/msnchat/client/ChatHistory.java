package msnchat.client;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;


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

    public List<String> load() {
        List<String> lines = new ArrayList<>();
        if (!file.isFile()) {
            return lines;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.out.println("Loading " + file + " failed");
        }
        return lines;
    }
}