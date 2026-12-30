public class zad5 {


}
public static class InsufficientFundsException extends Exception{
    public String message;
    public InsufficientFundsException(String message){
        this.message = message;
    }

}

public static class BankAccount {

    public BankAccount(double balance) {
        this.balance = balance;
    }

    double balance;
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than 0.");

        if(amount > balance) throw new InsufficientFundsException("Insufficient funds.");

        balance -= amount;
    }
}

static void main(String[] args) {
    BankAccount bankAccount = new BankAccount(123123);
    try {

        bankAccount.withdraw(12000);
        System.out.println(bankAccount.balance);
    }catch (Exception e){
        System.out.println("Bank Account not found");
    }
}
