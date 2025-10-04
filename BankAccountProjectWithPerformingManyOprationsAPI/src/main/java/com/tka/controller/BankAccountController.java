package com.tka.controller;

import java.util.List;
import java.util.Scanner;
import com.tka.entity.BankAccount;
import com.tka.service.BankAccountService;

public class BankAccountController {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccountService service = new BankAccountService();
        int choice;

        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Show All Accounts");
            System.out.println("3. Update Account");
            System.out.println("4. Delete Account");
            System.out.println("5. Show Specific Column");
            System.out.println("6. Restriction Example");
            System.out.println("7. Get By Id");
            System.out.println("8. Aggregates");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();
                    System.out.print("Enter Holder Name: ");
                    String name = sc.next();
                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();
                    System.out.print("Enter Account Type: ");
                    String type = sc.next();
                    System.out.print("Enter Created Date: ");
                    String date = sc.next();
                    System.out.print("Enter Branch: ");
                    String branch = sc.next();
                    BankAccount account = new BankAccount(accNo, name, balance, type, date, branch);
                    System.out.println(service.createAccount(account));
                    break;

                case 2:
                    List<BankAccount> list = service.showAllAccounts();
                    for (BankAccount acc : list) {
                        System.out.println(acc.getAccountNo() + " " + acc.getAccountHolderName() + " " + acc.getBalance());
                    }
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    int id = sc.nextInt();
                    System.out.print("Enter New Balance: ");
                    double newBal = sc.nextDouble();
                    System.out.println(service.updateAccount(id, newBal));
                    break;

                case 4:
                    System.out.print("Enter Account No: ");
                    int delId = sc.nextInt();
                    System.out.println(service.deleteAccount(delId));
                    break;

                case 5:
                    List<String> names = service.getSpecificColumn();
                    for (String n : names) {
                        System.out.println(n);
                    }
                    break;

                case 6:
                    List<BankAccount> richAccs = service.restrictionExample();
                    for (BankAccount r : richAccs) {
                        System.out.println(r.getAccountNo() + " " + r.getAccountHolderName() + " " + r.getBalance());
                    }
                    break;

                case 7:
                    System.out.print("Enter Account No: ");
                    int getId = sc.nextInt();
                    BankAccount acc = service.getById(getId);
                    if (acc != null) {
                        System.out.println(acc.getAccountNo() + " " + acc.getAccountHolderName() + " " + acc.getBalance());
                    } else {
                        System.out.println("Account Not Found");
                    }
                    break;

                case 8:
                    Object[] result = service.getAggregates();
                    System.out.println("Total Accounts: " + result[0]);
                    System.out.println("Max Balance: " + result[1]);
                    System.out.println("Min Balance: " + result[2]);
                    System.out.println("Avg Balance: " + result[3]);
                    System.out.println("Sum Balance: " + result[4]);
                    break;

                case 0:
                    System.out.println("Exit");
                    break;
            }

        } while (choice != 0);

        sc.close();
    }
}
