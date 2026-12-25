// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 4: Abstraction - test program

public class NotificationTest {

    public static void main(String[] args) {
        String longMessage = "Dear student, the DCIT 201 lab for this week has been moved to Friday "
                + "at 10am in the main computer lab. Please come with your laptop and your student "
                + "ID card, and make sure Java is installed before you arrive.";

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab starts at 10am"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment has been received by the faculty"));
        service.add(new PushNotification("tok_abc12345", "New grade posted"));

        // Invalid recipients
        service.add(new SmsNotification("12345", "This should fail"));
        service.add(new EmailNotification("ama-at-gmail.com", "This should fail"));
        service.add(new PushNotification("tok_123", "This should fail"));

        System.out.println("Long SMS has " + longMessage.length() + " characters");

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        // Push and the invalid ones should not appear here
        System.out.println("--- Scheduling ---");
        service.scheduleAll("2027-01-15 08:00");
    }
}
