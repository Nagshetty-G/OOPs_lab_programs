package reports;
import transaction.Account;
public class TransactionReport {
    public void generateReport(Account acc) {
        System.out.println("--- Transaction Report ---");
        System.out.println("Account Number: " + acc.accountNumber);
        System.out.println("Current Balance: Rs." + acc.balance);
    }
}
