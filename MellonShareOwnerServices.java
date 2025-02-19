import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

class Shareholder {
    private String name;
    private String bankAccountNumber;
    private double accountBalance;
    private double dividend;

    public Shareholder(String name, String bankAccountNumber, double accountBalance) {
        this.name = name;
        this.bankAccountNumber = bankAccountNumber;
        this.accountBalance = accountBalance;
    }

    public String getName() {
        return name;
    }

    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public double getDividend() {
        return dividend;
    }

    public void issueDividend(double amount) {
        this.dividend = amount;
        this.accountBalance += amount;
    }
}

class Transaction {
    private static int transactionCount = 0;
    private int transactionId;
    private Shareholder shareholder;
    private Date date;
    private double sellValue;
    private double buyValue;

    public Transaction(Shareholder shareholder, double sellValue, double buyValue) {
        this.transactionId = ++transactionCount;
        this.shareholder = shareholder;
        this.date = new Date();
        this.sellValue = sellValue;
        this.buyValue = buyValue;
        processTransaction();
    }

    private void processTransaction() {
        double balance = shareholder.getAccountBalance();
        balance -= sellValue;
        balance += buyValue;
        shareholder.setAccountBalance(balance);
    }

    public void displayTransactionDetails() {
        System.out.println("Tran Id: " + transactionId);
        System.out.println("Shareholder Name: " + shareholder.getName());
        System.out.println("Bank Acc No: " + shareholder.getBankAccountNumber());
        System.out.println("Date: " + date);
        System.out.println("Share Sell Value: " + sellValue);
        System.out.println("Shares Buy Value: " + buyValue);
        System.out.println("Dividend: " + shareholder.getDividend());
        System.out.println("Acc Bal: " + shareholder.getAccountBalance());
        System.out.println("--------------------------------------------------");
    }
}

public class MellonShareOwnerServices {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take user input for Shareholder 1
        System.out.print("Enter the name of Shareholder 1: ");
        String name1 = scanner.nextLine();
        System.out.print("Enter the bank account number of Shareholder 1: ");
        String bankAccountNumber1 = scanner.nextLine();
        System.out.print("Enter the initial account balance of Shareholder 1: ");
        double accountBalance1 = scanner.nextDouble();

        Shareholder shareholder1 = new Shareholder(name1, bankAccountNumber1, accountBalance1);

        // Take user input for Shareholder 2
        scanner.nextLine();  // Consume the newline character
        System.out.print("Enter the name of Shareholder 2: ");
        String name2 = scanner.nextLine();
        System.out.print("Enter the bank account number of Shareholder 2: ");
        String bankAccountNumber2 = scanner.nextLine();
        System.out.print("Enter the initial account balance of Shareholder 2: ");
        double accountBalance2 = scanner.nextDouble();

        Shareholder shareholder2 = new Shareholder(name2, bankAccountNumber2, accountBalance2);

        List<Transaction> transactions = new ArrayList<>();

        // Issue dividends to shareholders
        System.out.print("Enter the dividend for Shareholder 1: ");
        double dividend1 = scanner.nextDouble();
        shareholder1.issueDividend(dividend1);

        System.out.print("Enter the dividend for Shareholder 2: ");
        double dividend2 = scanner.nextDouble();
        shareholder2.issueDividend(dividend2);

        // Record transactions for Shareholder 1
        System.out.print("Enter the sell value for Shareholder 1: ");
        double sellValue1 = scanner.nextDouble();
        System.out.print("Enter the buy value for Shareholder 1: ");
        double buyValue1 = scanner.nextDouble();
        transactions.add(new Transaction(shareholder1, sellValue1, buyValue1));

        // Record transactions for Shareholder 2
        System.out.print("Enter the sell value for Shareholder 2: ");
        double sellValue2 = scanner.nextDouble();
        System.out.print("Enter the buy value for Shareholder 2: ");
        double buyValue2 = scanner.nextDouble();
        transactions.add(new Transaction(shareholder2, sellValue2, buyValue2));

        // Display transaction details
        for (Transaction transaction : transactions) {
            transaction.displayTransactionDetails();
        }

        scanner.close();
    }
}