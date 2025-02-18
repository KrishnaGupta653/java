import java.util.*;
class ShareHolder {
    String name;
    String bankAccount;
    int totalShares;
    double accountBalance;

    public ShareHolder(String name, String bankAccount, int totalShares, double accountBalance) {
        this.name = name;
        this.bankAccount = bankAccount;
        this.totalShares = totalShares;
        this.accountBalance = accountBalance;
    }
}

class Transaction {
    String trans_Id;
    Date date;
    int noOfShares;
    double trans_value;
    String trans_Type;

    public Transaction(String trans_Id, Date date, int noOfShares, double trans_value, String trans_Type) {
        this.trans_Id = trans_Id;
        this.date = date;
        this.noOfShares = noOfShares;
        this.trans_value = trans_value;
        this.trans_Type = trans_Type;
    }
}

class MellonShareOwnerServices {
    private List<ShareHolder> shareHolders = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public void addShareHolder(String name, String bankAccount, int totalShares, double accountBalance) {
        shareHolders.add(new ShareHolder(name, bankAccount, totalShares, accountBalance));
    }
    public void buyShares(String trans_Id, String shareHolderName, int sharesToBuy, double pricePerShare) {
        for (ShareHolder holder : shareHolders) {
            if (holder.name.equals(shareHolderName)) {
                double trans_value = sharesToBuy * pricePerShare;
                if (holder.accountBalance >= trans_value) {
                    holder.totalShares += sharesToBuy;
                    holder.accountBalance -= trans_value;
                    transactions.add(new Transaction(trans_Id, new Date(), sharesToBuy, trans_value, "Buy"));
                    System.out.println("Shares bought successfully!");
                } 
                else {
                    System.out.println("Insufficient balance!");
                }
                return;
            }
        }
        System.out.println("Shareholder not found!");
    }

    public void sellShares(String trans_Id, String shareHolderName, int sharesToSell, double pricePerShare) {
        for (ShareHolder holder : shareHolders) {
            if (holder.name.equals(shareHolderName)) {
                if (holder.totalShares >= sharesToSell) {
                    double trans_value = sharesToSell * pricePerShare;
                    holder.totalShares -= sharesToSell;
                    holder.accountBalance += trans_value;
                    transactions.add(new Transaction(trans_Id, new Date(), sharesToSell, trans_value, "Sell"));
                    System.out.println("Shares sold successfully!");
                } else {
                    System.out.println("Insufficient shares to sell!");
                }
                return;
            }
        }
        System.out.println("Shareholder not found!");
    }

    public void issueDividends(double dividendPerShare) {
        for (ShareHolder holder : shareHolders) {
            double dividend = holder.totalShares * dividendPerShare;
            holder.accountBalance += dividend;
            System.out.println("Dividend issued to " + holder.name + ": " + dividend);
        }
    }

    public void displayTransactions() {
        System.out.printf("%-10s %-15s %-10s %-15s %-10s %-15s %-15s\n", "Tran Id", "Shareholder", "Bank Acc", "Date", "No Share", "Sell Value", "Buy Value");
        for (Transaction transaction : transactions) {
            System.out.printf("%-10s %-15s %-10s %-15s %-10d %-15.2f %-15s\n",
                transaction.trans_Id, "ShareholderName", "BankAcc", transaction.date.toString(),
                transaction.noOfShares, transaction.trans_Type.equals("Sell") ? transaction.trans_value : 0.0,
                transaction.trans_Type.equals("Buy") ? transaction.trans_value : 0.0);
        }
    }

    public void displayShareHolderDetails() {
        System.out.printf("%-15s %-15s %-15s %-15s\n", "Name", "Bank Account", "Total Shares", "Account Balance");
        for (ShareHolder holder : shareHolders) {
            System.out.printf("%-15s %-15s %-15d %-15.2f\n", holder.name, holder.bankAccount, holder.totalShares, holder.accountBalance);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MellonShareOwnerServices service = new MellonShareOwnerServices();

        service.addShareHolder("Krishna", "BankAcc1", 100, 10000.0);
        service.addShareHolder("Kartavya", "BankAcc2", 150, 15000.0);

        service.buyShares("T001", "Krishna", 10, 100.0);
        service.sellShares("T002", "Kartavya", 20, 150.0);

        service.issueDividends(2.0);

        service.displayShareHolderDetails();
        service.displayTransactions();
    }
}
