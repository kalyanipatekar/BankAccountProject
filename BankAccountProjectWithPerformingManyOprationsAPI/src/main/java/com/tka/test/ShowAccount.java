package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

public class ShowAccount {
    public static void main(String[] args) {
        SessionFactory factory = hibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        BankAccount bankAccount = session.get(BankAccount.class, "10004");

        if (bankAccount != null) {
            bankAccount.display();
        } else {
            System.out.println("No account found with given ID!");
        }

        session.close();
        factory.close();
    }
}
