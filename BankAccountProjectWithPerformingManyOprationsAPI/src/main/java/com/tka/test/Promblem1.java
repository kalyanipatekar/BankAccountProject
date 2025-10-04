package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

public class Promblem1 {
    public static void main(String[] args) {
        SessionFactory sf = hibernateConfig.getSessionFactory();
        Session session = sf.openSession(); 

        Criteria criteria = session.createCriteria(BankAccount.class);
        criteria.setProjection(Projections.max("balance"));
        List<?> list = criteria.list();

        if (!list.isEmpty() && list.get(0) != null) {
            double maxbalance = ((Number) list.get(0)).doubleValue();

            Criteria criteria2 = session.createCriteria(BankAccount.class);
            SimpleExpression eq = Restrictions.eq("balance", maxbalance);
            criteria2.add(eq);

            List<BankAccount> result = criteria2.list();
            for(BankAccount ba : result) {
                System.out.println(ba);
            }
        } else {
            System.out.println("No records found in BankAccount table!");
        }

        
    }
}
