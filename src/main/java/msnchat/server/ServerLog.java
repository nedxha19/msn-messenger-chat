package msnchat.server;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ServerLog {
    private final String fileName;

    public ServerLog(String fileName) {
        this.fileName = fileName;
    }

    public void write(String line) {
        System.out.println("Log: " + line);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(line + "\n");
        } catch (IOException e) {
            System.out.println("Writing to " + fileName + " failed");
        }
    }
}
