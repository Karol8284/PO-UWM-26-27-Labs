import java.util.UUID;

public class BankAccount {
    private String owner;
    private double balance;

    public class Transaction{
        protected String description;
        protected UUID amount;

        public String print() {
            return "Transaction{" +
                "description='" + description + '\'' +
                ", amount=" + amount +
                '}';
        }
    }
}
