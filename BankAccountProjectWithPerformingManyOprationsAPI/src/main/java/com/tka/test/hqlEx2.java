package com.tka.test;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

public class hqlEx2 {
    public static void main(String[] args) {
        SessionFactory sf = hibernateConfig.getSessionFactory();
        Session session = sf.openSession(); 

        String hql = "from BankAccount where balance>500";
        Query<BankAccount> query = session.createQuery(hql, BankAccount.class);
        List<BankAccount> list = query.list();

        for (BankAccount bankAccount : list) {
            bankAccount.display();
        }

        session.close();
        sf.close();
    }
}
