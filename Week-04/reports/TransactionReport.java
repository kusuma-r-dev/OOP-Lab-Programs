/*
Develop a Java program to create a package transaction containing a class Account 
with members Account Number and Balance. Include methods for deposit and withdrawal.
Create another package reports containing a class to generate transaction reports. 
Import both packages into a main application.
*/
package reports;
import transaction.Account;
public class TransactionReport {
    public void generateTransactionReport(Account a){
        System.out.println("*** Account Details ***");
        System.out.println("Account Number : " + a.AccountNumber);
        System.out.println("Current Balance : Rs. " + a.showBalance());
    }
}
