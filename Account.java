public class Account {
    private int number;
    private String holder;
    private double balance;
    private double withdrawLimit;

    public Account(int number, String holder, double balance, double withdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public int getNumber() { return number; }
    public String getHolder() { return holder; }
    public double getBalance() { return balance; }
    public double getWithdrawLimit() { return withdrawLimit; }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > withdrawLimit) {
            throw new IllegalArgumentException("Withdraw error: Amount exceeds withdraw limit");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Withdraw error: Insufficient balance");
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return "Account " + number + ", Holder: " + holder + ", Balance: $" + String.format("%.2f", balance);
    }
}

