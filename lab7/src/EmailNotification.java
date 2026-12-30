public class EmailNotification extends Notification implements Loggable {
    public EmailNotification(String recipient) {
        super(recipient);
    }

    @Override
    public void send() {
        System.out.println("Email do: " + getRecipient());
    }

    @Override
    public void log() {
        System.out.println("Log email: " + getRecipient());
    }
}
