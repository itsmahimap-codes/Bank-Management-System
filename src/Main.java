
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        int choice = 0;

        do {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money");
            System.out.println("7. Check Balance");
            System.out.println("8. Transaction History");
            System.out.println("9. Delete Account");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    if (name.trim().isEmpty() || !Double.isFinite(balance) || balance < 0) {
                        System.out.println("Invalid account details!");
                        break;
                    }

                    bank.createAccount(new BankAccount(accNo, name, balance));
                    break;

                case 2:
                    bank.displayAllAccounts();
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    bank.searchAccount(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int depositAcc = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    bank.depositMoney(depositAcc, depositAmount);
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int withdrawAcc = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    bank.withdrawMoney(withdrawAcc, withdrawAmount);
                    break;

                case 6:
                    System.out.print("Enter Sender Account Number: ");
                    int sender = sc.nextInt();

                    System.out.print("Enter Receiver Account Number: ");
                    int receiver = sc.nextInt();

                    System.out.print("Enter Transfer Amount: ");
                    double amount = sc.nextDouble();

                    bank.transferMoney(sender, receiver, amount);
                    break;

                case 7:
                    System.out.print("Enter Account Number: ");
                    bank.checkBalance(sc.nextInt());
                    break;

                case 8:
                    System.out.print("Enter Account Number: ");
                    bank.transactionHistory(sc.nextInt());
                    break;

                case 9:
                    System.out.print("Enter Account Number: ");
                    bank.deleteAccount(sc.nextInt());
                    break;

                case 10:
                    System.out.println("Thank you for using our banking system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 10);

        sc.close();
    }
}
