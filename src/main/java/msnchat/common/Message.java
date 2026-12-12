package msnchat.common;

import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;


public abstract class Message {
    protected final String time;

    protected Message(String time) {
        this.time = time;
    }

    protected static String now() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }

    public abstract String toProtocolLine();

    public static Message fromProtocolLine(String line) throws ProtocolException {
        String type = Protocol.split(line, 2).get(0);
        if (type.equals(Protocol.MESSAGE)) {
            List<String> parts = Protocol.split(line, 5);
            if (parts.size() == 5) {
                return new TextMessage(parts.get(1), parts.get(2), parts.get(4), parts.get(3));
            }
        } else if (type.equals(Protocol.SYSTEM)) {
            List<String> parts = Protocol.split(line, 3);
            if (parts.size() == 3) {
                return new SystemMessage(parts.get(2), parts.get(1));
            }
        }
        throw new ProtocolException("Ungültige Zeile: " + line);
    }
}