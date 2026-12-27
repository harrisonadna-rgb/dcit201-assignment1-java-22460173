// Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 4: Abstraction (PushNotification)

public class PushNotification extends Notification implements Schedulable {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.startsWith("tok_") && r.length() >= 10;
    }

    @Override
    public double getCost() {
        return 0.02;
    }

    @Override
    public String schedule(String dateTime) {
        return "Push to " + getRecipient() + " scheduled for " + dateTime;
    }
}
