public class Question44 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.accountHolder = "Meshal";
        account.balance = 500;

        System.out.println("Before deposit:");
        account.displayBalance();

        account.deposit(250.50);

        System.out.println("After deposit:");
        account.displayBalance();
    }
}

class BankAccount {
    public String accountHolder;
    public double balance;

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void displayBalance() {
        System.out.println("Account holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}
