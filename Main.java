package Warmup.BankManagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Show Bank accounts");
            System.out.println("5.SaveAccounts");
            System.out.println("6.Exit");

            System.out.println("Enter your choice : ");
            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    bank.CreateAccount();
                    break;

                case 2:
                    bank.deposit();
                    break;

                case 3:
                    bank.withdraw();
                    break;
                case 4:
                    bank.showdetails();
                    break;
                case 5:
                    bank.saveAccounts();
                    break;
                case 6:
                    System.exit(0);
            }
        }
    }
}
