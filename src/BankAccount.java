public class BankAccount {
    int accountNumber;
    double balance;

    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            balance += amount;

        }


    }

    public void withdraw(double amount) {
        if (balance > amount) {
            balance -= amount;
        }

    }

    public void displayBalance() {
        System.out.println("account number= "+accountNumber+", balance= " + balance);
    }
}
