// Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 4: Abstraction (Notification)

import java.util.Locale;

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = (message == null) ? "" : message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    // final: no subclass can change how sending works
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid recipient '" + recipient + "' for " + getChannel();
        }
        String preview = (message.length() > 30) ? message.substring(0, 30) + "..." : message;
        return String.format(Locale.US, "[%s] To: %s | Message: %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}