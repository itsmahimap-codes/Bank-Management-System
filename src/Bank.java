
import java.util.ArrayList;

public class Bank {

    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void createAccount(BankAccount account) {

        if (findAccount(account.getAccountNumber()) != null) {
            System.out.println("Account number already exists!");
            return;
        }

        accounts.add(account);
        System.out.println("Account created successfully!");
    }

    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (BankAccount account : accounts) {
            account.displayAccount();
        }
    }

    public BankAccount findAccount(int accountNumber) {

        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    public void searchAccount(int accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.displayAccount();
        } else {
            System.out.println("Account not found!");
        }
    }

    public void depositMoney(int accountNumber, double amount) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    public void withdrawMoney(int accountNumber, double amount) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    public void transferMoney(int senderNumber, int receiverNumber, double amount) {

        BankAccount sender = findAccount(senderNumber);
        BankAccount receiver = findAccount(receiverNumber);

        if (sender == null || receiver == null) {
            System.out.println("Sender or receiver account not found!");
            return;
        }

        if (senderNumber == receiverNumber) {
            System.out.println("Cannot transfer money to the same account!");
            return;
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid transfer amount!");
            return;
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient balance!");
            return;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        sender.addTransaction("Transferred " + amount + " to account " + receiverNumber);
        receiver.addTransaction("Received " + amount + " from account " + senderNumber);

        System.out.println("Money transferred successfully!");
    }

    public void checkBalance(int accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            System.out.printf("Available Balance: %.2f%n", account.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    public void transactionHistory(int accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.displayTransactions();
        } else {
            System.out.println("Account not found!");
        }
    }

    public void deleteAccount(int accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        if (account.getBalance() != 0) {
            System.out.println("Cannot delete account with remaining balance!");
            return;
        }

        accounts.remove(account);
        System.out.println("Account deleted successfully!");
    }
}
