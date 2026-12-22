package msnchat.common;
import java.util.ArrayList;
import java.util.List;


public class Protocol {
    public static final int PORT = 4711;
    public static final String SEPARATOR = ";";
    public static final int NO_LIMIT = 0;
    public static final String LOGIN = "LOGIN";
    public static final String LOGIN_OK = "LOGIN_OK";
    public static final String LOGIN_FAILED = "LOGIN_FAILED";
    public static final String USERS = "USERS";
    public static final String MESSAGE = "MSG";
    public static final String SYSTEM = "SYS";
    public static final String STATUS = "STATUS";
    public static final String STATUS_AVAILABLE = "verfügbar";
    public static final String STATUS_BUSY = "beschäftigt";

    private Protocol() {

    }
    public static List<String> split(String line, int limit) {
        List<String> parts = new ArrayList<>();
        int start = 0;
        while (limit == NO_LIMIT || parts.size() < limit - 1) {
            int end = line.indexOf(SEPARATOR, start);
            if (end < 0) {
                break;
            }
            parts.add(line.substring(start, end));
            start = end + 1;
        }
        parts.add(line.substring(start));
        return parts;
    }

}
