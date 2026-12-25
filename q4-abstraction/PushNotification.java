// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 4: Abstraction - Push (not Schedulable)

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    // Token starts with tok_ and has at least 12 characters
    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_") && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
