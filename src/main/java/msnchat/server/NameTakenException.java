package msnchat.server;

public class NameTakenException extends Exception {
    public NameTakenException(String name) {
        super("Der Name " + name + " ist schon vergeben");
    }
}
