package application;

import entities.BankAcount;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        BankAcount bankAcount;

        System.out.println("Enter account Number:");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter account holder:");
        String holder = sc.nextLine();
        System.out.println("Is there na initial deposit (y/n)?");
        char question = sc.next().charAt(0);

        if (question == 'y'){
            System.out.println("Enter initial deposit value: ");
            double initalDeposit = sc.nextDouble();
            bankAcount = new BankAcount(number, holder, initalDeposit);
        }

        else {
            bankAcount = new BankAcount(number, holder);
        }

        System.out.println();
        System.out.println(bankAcount);

        System.out.println();
        System.out.println("Enter a deposit value: ");
        double depositValue = sc.nextDouble();
        bankAcount.deposit(depositValue);
        System.out.println("Updated account data: ");
        System.out.println(bankAcount);


        System.out.println();
        System.out.println("Enter a withdraw value: ");
        double withDrawValue = sc.nextDouble();
        bankAcount.withdraw(withDrawValue);
        System.out.println("Updated account data: ");
        System.out.println(bankAcount);

    }
}