import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.text.SimpleDateFormat;

class Shareholder {
    private String name;
    private String bankAccountNumber;
    private double balance;
    private int sharesOwned;

    public Shareholder(String name, String bankAccountNumber, double balance) {
        this.name = name;
        this.bankAccountNumber = bankAccountNumber;
        this.balance = balance;
        this.sharesOwned = 0;
    }

    public String getName() {
        return name;
    }

    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getSharesOwned() {
        return sharesOwned;
    }

    public void buyShares(int shares, double pricePerShare) {
        double totalCost = shares * pricePerShare;
        if (balance >= totalCost) {
            balance -= totalCost;
            sharesOwned += shares;
            System.out.println(shares + " shares bought successfully.");
        } else {
            System.out.println("Insufficient balance to buy shares.");
        }
    }

    public void sellShares(int shares, double pricePerShare) {
        if (sharesOwned >= shares) {
            double totalGain = shares * pricePerShare;
            balance += totalGain;
            sharesOwned -= shares;
            System.out.println(shares + " shares sold successfully.");
        } else {
            System.out.println("Not enough shares to sell.");
        }
    }

    public void issueDividend(double dividendPerShare) {
        double totalDividend = sharesOwned * dividendPerShare;
        balance += totalDividend;
        System.out.println("Dividend issued: " + totalDividend);
    }

    public void displayInfo() {
        System.out.println("Shareholder Name: " + name);
        System.out.println("Bank Account Number: " + bankAccountNumber);
        System.out.println("Account Balance: " + balance);
        System.out.println("Shares Owned: " + sharesOwned);
    }
}

class Transaction {
    private int transactionId;
    private String shareholderName;
    private String bankAccountNumber;
    private String date;
    private String type; // "buy" or "sell"
    private int shares;
    private double shareValue;
    private double transactionValue;

    public Transaction(int transactionId, String shareholderName, String bankAccountNumber, String type, int shares, double shareValue) {
        this.transactionId = transactionId;
        this.shareholderName = shareholderName;
        this.bankAccountNumber = bankAccountNumber;
        this.type = type;
        this.shares = shares;
        this.shareValue = shareValue;
        this.transactionValue = shares * shareValue;
        this.date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    public void displayTransaction() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Shareholder Name: " + shareholderName);
        System.out.println("Bank Account Number: " + bankAccountNumber);
        System.out.println("Date: " + date);
        System.out.println("Transaction Type: " + type);
        System.out.println("Number of Shares: " + shares);
        System.out.println("Share Value: " + shareValue);
        System.out.println("Transaction Value: " + transactionValue);
    }
}

class ShareMarket {
    private List<Shareholder> shareholders;
    private List<Transaction> transactions;
    private int nextTransactionId = 1;

    public ShareMarket() {
        shareholders = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public void addShareholder(Shareholder shareholder) {
        shareholders.add(shareholder);
    }

    public void buyShares(String shareholderName, int shares, double pricePerShare) {
        for (Shareholder shareholder : shareholders) {
            if (shareholder.getName().equals(shareholderName)) {
                shareholder.buyShares(shares, pricePerShare);
                transactions.add(new Transaction(nextTransactionId++, shareholderName, shareholder.getBankAccountNumber(), "buy", shares, pricePerShare));
                return;
            }
        }
        System.out.println("Shareholder not found.");
    }

    public void sellShares(String shareholderName, int shares, double pricePerShare) {
        for (Shareholder shareholder : shareholders) {
            if (shareholder.getName().equals(shareholderName)) {
                shareholder.sellShares(shares, pricePerShare);
                transactions.add(new Transaction(nextTransactionId++, shareholderName, shareholder.getBankAccountNumber(), "sell", shares, pricePerShare));
                return;
            }
        }
        System.out.println("Shareholder not found.");
    }

    public void issueDividends(double dividendPerShare) {
        for (Shareholder shareholder : shareholders) {
            shareholder.issueDividend(dividendPerShare);
        }
    }

    public void displayShareholders() {
        for (Shareholder shareholder : shareholders) {
            shareholder.displayInfo();
            System.out.println("--------------------------");
        }
    }

    public void displayTransactions() {
        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
            System.out.println("--------------------------");
        }
    }
}

public class main1 {
    public static void main(String[] args) {
        ShareMarket market = new ShareMarket();
        Scanner scanner = new Scanner(System.in);

        // Sample shareholders
        market.addShareholder(new Shareholder("Alice", "111111111", 10000));
        market.addShareholder(new Shareholder("Bob", "222222222", 20000));

        boolean running = true;
        while (running) {
            System.out.println("\nMellon Share Owner Services");
            System.out.println("1. Buy Shares");
            System.out.println("2. Sell Shares");
            System.out.println("3. Issue Dividends");
            System.out.println("4. Display Shareholders");
            System.out.println("5. Display Transactions");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Shareholder Name: ");
                    String buyerName = scanner.nextLine();
                    System.out.print("Enter Number of Shares: ");
                    int sharesToBuy = scanner.nextInt();
                    System.out.print("Enter Price per Share: ");
                    double buyPrice = scanner.nextDouble();
                    market.buyShares(buyerName, sharesToBuy, buyPrice);
                    break;

                case 2:
                    System.out.print("Enter Shareholder Name: ");
                    String sellerName = scanner.nextLine();
                    System.out.print("Enter Number of Shares: ");
                    int sharesToSell = scanner.nextInt();
                    System.out.print("Enter Price per Share: ");
                    double sellPrice = scanner.nextDouble();
                    market.sellShares(sellerName, sharesToSell, sellPrice);
                    break;

                case 3:
                    System.out.print("Enter Dividend per Share: ");
                    double dividend = scanner.nextDouble();
                    market.issueDividends(dividend);
                    break;

                case 4:
                    market.displayShareholders();
                    break;

                case 5:
                    market.displayTransactions();
                    break;

                case 6:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}
