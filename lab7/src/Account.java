public class Account {
    private double balance;
    private String owner;

    public Account(
        String owner,
        double balance
    ) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount)
    {
        this.balance += amount;
    }
}
