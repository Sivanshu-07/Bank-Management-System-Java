package Warmup.BankManagement;

public class BankAccount {

    private int accNo;
    private String accHolder;
    private double balance;

    public BankAccount(double balance, String accHolder, int accNo) {
        this.balance = balance;
        this.accHolder = accHolder;
        this.accNo = accNo;
    }

    public void deposit(double amount){
        if(amount < 0){
            System.out.println("Amount must be positive!");
        }
        else {
            balance += amount;
            System.out.println("Amount "+amount+" successfully deposited. ");
        }
    }
    public void withdraw(double amount){
        if (amount<0){
            System.out.println("Amount Must be positive!");
        }
        else if (amount>balance){
            System.out.println("Insufficient Balance!");
        }
        else{ // balance>=amount
            balance -= amount;
            System.out.println("Amount "+amount+" withdrawn successfully.");
        }
    }
    public double checkbalance(){
        return balance;
    }
    public void displayAccount(){
        System.out.println("Account Number : "+accNo);
        System.out.println("Account Holder Name : "+accHolder);
        System.out.println("Balance : "+balance);
    }

    public int getAccNo() {
        return accNo;
    }

    public String getAccHolder() {
        return accHolder;
    }

    public double getBalance() {
        return balance;
    }
}
