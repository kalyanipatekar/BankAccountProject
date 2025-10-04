package com.tka.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "bank_account")
public class BankAccount {

    @Id
    private int accountNo;
    private String accountHolderName;
    private double balance;
    private String accountType;
    private String createdDate;
    private String branch;

    public BankAccount() {}

    public BankAccount(int accountNo, String accountHolderName, double balance, String accountType, String createdDate, String branch) {
        this.accountNo = accountNo;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
        this.createdDate = createdDate;
        this.branch = branch;
    }

    public int getAccountNo() {
        return accountNo;
    }
    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void display() {
        System.out.println("Account No: " + accountNo +
                ", Holder Name: " + accountHolderName +
                ", Balance: " + balance +
                ", Type: " + accountType +
                ", Created Date: " + createdDate +
                ", Branch: " + branch);
    }
}
