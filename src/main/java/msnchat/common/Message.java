package msnchat.common;

import java.util.Date;
public abstract class Message {
    protected final String time;
    protected Message(String time) {
        this.time = time;
    }
    protected static String now() {
        return new Date().toString();
    }
    public abstract String toProtocolLine();
}
