package msnchat.server;

class NameTakenException extends Exception {
    NameTakenException(String name) {
        super("Der Name " + name + " ist schon vergeben");
    }
}
