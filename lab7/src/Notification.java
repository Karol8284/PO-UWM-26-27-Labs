import java.time.LocalDateTime;

// abstrakcyjna bo wszystkie powiadomienia mają recipient i createdAt
// Loggable jako interfejs żeby inne klasy też mogły go sobie dodać
public abstract class Notification {
    private String recipient;
    private LocalDateTime createdAt;

    protected Notification(String recipient) {
        this.recipient = recipient;
        this.createdAt = LocalDateTime.now();
    }

    public String getRecipient() {
        return recipient;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public abstract void send();
}
