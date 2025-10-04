package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

public class DeleteAccount {
    public static void main(String[] args) {
        // Get SessionFactory and Session
        SessionFactory factory = hibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        // Begin transaction
        Transaction tr = session.beginTransaction();

        // Load account by primary key
        BankAccount account = session.get(BankAccount.class, "1005"); // replace with actual accNo
        session.delete(account);
       tr.commit();
        }

        
       
      
    }

