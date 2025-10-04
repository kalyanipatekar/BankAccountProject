package com.tka.test;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

public class GetByIds {
    public static void main(String[] args) {
        SessionFactory factory = hibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        List<BankAccount> accounts = session.byMultipleIds( BankAccount.class)
                                            .multiLoad(2, 3, 2);

        for (BankAccount bankAccount : accounts) {
            if (bankAccount != null) {
                bankAccount.display();
            }
        }

        session.close();
        factory.close();
    }
}
