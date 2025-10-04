package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

public class CreateAccount {
    public static void main(String[] args) {

        // Create BankAccount object
        BankAccount account = new BankAccount();
        account.setAccNo("1005");
        account.setAccHolderName("Amit");
        account.setBalance(5000);
        account.setAccNo("SAVING"); // correct setter
        account.setOpeningDate("2025-09-30"); // correct setter

        // Get Session from HibernateConfig
        SessionFactory factory = hibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        Transaction tr = session.beginTransaction();
        session.save(account);
        tr.commit();

        System.out.println("✅ Account created successfully!");

       
    }
}
