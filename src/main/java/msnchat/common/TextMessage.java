package msnchat.common;

public class TextMessage extends Message {
    private final String sender;
    private final String receiver;
    private final String text;

    public TextMessage(String sender, String receiver, String text) {
        this(sender, receiver, text, now());
    }

    public TextMessage(String sender, String receiver, String text, String time) {
        super(time);
        this.sender = sender;
        this.receiver = receiver;
        this.text = text;
    }

    @Override
    public String toProtocolLine() {
        return Protocol.MESSAGE + Protocol.SEPARATOR + sender + Protocol.SEPARATOR
                + receiver + Protocol.SEPARATOR + time + Protocol.SEPARATOR + text;
    }

    @Override
    public String toString() {
        return "[" + time + "] " + sender + " an " + receiver + ": " + text;
    }
}