package Payment;

public class BlikPayment extends  Payment{
    public BlikPayment() {
    }

    @Override
    public void pay(double amount) {
        System.out.println(
            "Płatność BLIK: " + amount
        );
    }
}
