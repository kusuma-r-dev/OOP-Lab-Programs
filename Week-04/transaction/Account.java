/*
Develop a Java program to create a package transaction containing a class Account 
with members Account Number and Balance. Include methods for deposit and withdrawal.
Create another package reports containing a class to generate transaction reports. 
Import both packages into a main application.
*/
package transaction;

public class Account {
    public int AccountNumber;
    private double Balance;
    public Account(int Number, double bal){
        AccountNumber = Number;
        Balance = bal;
    }
    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Invalid amount. Please enter a positive number.");
            return ;
        }
        Balance += amount;
        System.out.println("Deposited Rs. " + amount);
    }
    public void withdrawal(double amount){
        if(amount <= 0 || amount > Balance){
            System.out.println("Invalid amount. Please enter a positive number.");
            return ;
        }
        Balance -= amount;
        System.out.println("Withdrawn Rs. " + amount);
    }
    public double showBalance(){
        return Balance;
    }
}
