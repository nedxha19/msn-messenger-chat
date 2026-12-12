package msnchat.common;

public class SystemMessage extends Message {
    private final String text;

    public SystemMessage(String text) {
        this(text, now());
    }

    public SystemMessage(String text, String time) {
        super(time);
        this.text = text;
    }

    @Override
    public String toProtocolLine() {
        return Protocol.SYSTEM + Protocol.SEPARATOR + time + Protocol.SEPARATOR + text;
    }

    @Override
    public String toString() {
        return "[" + time + "] " + text;
    }
}
