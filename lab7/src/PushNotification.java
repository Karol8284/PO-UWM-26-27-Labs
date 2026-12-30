public class PushNotification extends Notification implements Loggable {
    public PushNotification(String recipient) {
        super(recipient);
    }

    @Override
    public void send() {
        System.out.println("Push do: " + getRecipient());
    }

    @Override
    public void log() {
        System.out.println("Log push: " + getRecipient());
    }
}
