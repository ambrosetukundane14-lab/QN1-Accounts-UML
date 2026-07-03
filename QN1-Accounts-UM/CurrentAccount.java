public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double initialBalance, double overdraftLimit) {
        super(accountNumber, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount < -overdraftLimit) {
            System.out.println("Exceeds overdraft limit!");
        } else {
            setBalance(getBalance() - amount);
        }
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
    }
}