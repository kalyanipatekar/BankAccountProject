package com.tka.test;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.hibernateConfig;

import java.util.List;

public class SpecificColumnExample3 {

    public static void main(String[] args) {
        SessionFactory sf = hibernateConfig.getSessionFactory();
        Session session = sf.openSession();

        String hql = "select accountHolderName, balance from BankAccount";
        Query query = session.createQuery(hql);

        List<Object[]> list = query.list();

        for (Object[] obj : list) {
            System.out.println(obj[0]);
            System.out.println(obj[1]);
            System.out.println("-------------------------");
        }

        session.close();
        sf.close();
    }
}
