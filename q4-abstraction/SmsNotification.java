// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 4: Abstraction - SMS

public class SmsNotification extends Notification implements Schedulable {

    private static final double COST_PER_PART = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    // 10 digits starting with 0
    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    // Math.ceil rounds up, so 161 characters counts as 2 parts
    @Override
    public double getCost() {
        double parts = Math.ceil(getMessage().length() / 160.0);
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
