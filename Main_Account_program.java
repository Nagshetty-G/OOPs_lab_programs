import transaction.Account;
import reports.TransactionReport;
public class Main_Account_program{
    public static void main(String[] args) {
        Account acc = new Account(1001, 5000);
        TransactionReport report = new TransactionReport();
        acc.deposit(2000);
        acc.withdraw(1500);
        report.generateReport(acc);
        System.out.println("NAGSHETTY");
        System.out.println("1WN25CS141");
}}