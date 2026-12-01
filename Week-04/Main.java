import transaction.Account;
import reports.TransactionReport;
public class Main {
    public static void main(String args[]){
        Account a1 = new Account(4588, 400000);
        a1.deposit(5600);
        a1.withdrawal(500);
        TransactionReport r1 = new TransactionReport();
        r1.generateTransactionReport(a1);
    }
}
