// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 4: Abstraction (Student Notification Service) - abstract class

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel must write its own version of these
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: every channel sends in the same way
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return String.format("[%s] To: %s | %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
