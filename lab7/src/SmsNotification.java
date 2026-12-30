public class SmsNotification extends Notification {
    public SmsNotification(String recipient) {
        super(recipient);
    }

    @Override
    public void send() {
        System.out.println("SMS do: " + getRecipient());
    }
}
