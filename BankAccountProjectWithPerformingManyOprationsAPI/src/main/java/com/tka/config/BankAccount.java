package com.tka.config;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class BankAccount {
    @Id
    private String accNo;
    private String accHolderName;
    private double balance;
    private String accType;
    private String openingDate;

    public String getAccNo() { return accNo; }
    public void setAccNo(String accNo) { this.accNo = accNo; }

    public String getAccHolderName() { return accHolderName; }
    public void setAccHolderName(String accHolderName) { this.accHolderName = accHolderName; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String getAccType() { return accType; }
    public void setAccType(String accType) { this.accType = accType; }

    public String getOpeningDate() { return openingDate; }
    public void setOpeningDate(String openingDate) { this.openingDate = openingDate; }

    public void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + accHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("Account Type: " + accType);
        System.out.println("Opening Date: " + openingDate);
    }
}
