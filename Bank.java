package Warmup.BankManagement;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileReader;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Bank {
    ArrayList<BankAccount> accounts = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    public Bank(){
        loadAccounts();
    }
    public void loadAccounts(){
        try{
            Gson gson = new Gson();
            FileReader reader = new FileReader("accounts.json");

            BankAccount[] arr = gson.fromJson(reader,BankAccount[].class);

            if(arr!=null){
                for(BankAccount acc : arr){
                    accounts.add(acc);
                }
            }
            reader.close();
            System.out.println("Accounts Loaded Successfully");
        }catch (Exception e){
            System.out.println("Json File empty or not found");
        }
    }

//    Load → Gson
//    Save → GsonBuilder + PrettyPrinting

    public void saveAccounts(){
        try {
            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();
            FileWriter writer = new FileWriter("accounts.json");
            gson.toJson(accounts, writer);
            writer.close();
            System.out.println("Accounts Saved Successfully");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void CreateAccount(){

        try {

            System.out.println("Enter the account number : ");
            int accNo = sc.nextInt();

            if(findaccount(accNo)){
                System.out.println("Account Number Already exist");
                return;
            }
            sc.nextLine();

            System.out.println("Enter Account Holder Name : ");
            String name = sc.nextLine();

            System.out.println("Enter initial deposit : ");
            double balance = sc.nextDouble();

            accounts.add(new BankAccount(balance,name,accNo));

            System.out.println("Account Created successfully!");

        }
        catch(Exception e){
            System.out.println("Invalid Input! Please enter correct values.");
            sc.nextLine();
        }
    }
    public boolean findaccount(int accNo){
        for(BankAccount acc : accounts){
            if(acc.getAccNo()==accNo){
                return true;
            }
        }
        return false;
    }
    public BankAccount getaccNo(int accNo){
        for (BankAccount acc : accounts){
            if(acc.getAccNo()==accNo){
                return acc;
            }
        }
        return null;
    }
    public void deposit(){
        System.out.println("Enter the account Number in which you need to deposit the amount : ");
        int accNo = sc.nextInt();

        BankAccount acc = getaccNo(accNo);

        if(acc==null){
            System.out.println("Account Number does not exist ! ");
            return;
        }
        System.out.println("Enter the amount you need to deposit : ");
        double amount = sc.nextDouble();
        acc.deposit(amount);
    }
    public void withdraw(){
        System.out.println("Enter the account Number from which you want to withdraw money : ");
        int accNo = sc.nextInt();

        BankAccount acc = getaccNo(accNo);

        if(acc==null){
            System.out.println("Account Number does not exist ! ");
            return;
        }
        System.out.println("Enter the amount you need to withdraw : ");
        double amount = sc.nextDouble();
        acc.withdraw(amount);
    }
    public void showdetails(){
        if(accounts.isEmpty()){
            System.out.println("No Accounts Found!");
            return;
        }
        for(BankAccount acc : accounts){
            acc.displayAccount();
        }
    }
}
