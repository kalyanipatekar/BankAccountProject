package com.tka.test;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

import java.util.List;

public class RestrictionEx1 {

    public static void main(String[] args) {
        SessionFactory factory = hibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        Criteria criteria = session.createCriteria(BankAccount.class);
          SimpleExpression in=Restrictions.eq("accountHolderName","Amol");
        // Restriction: balance > 500
       // criteria.add(Restrictions.gt("balance", 500.0));
       // criteria.add(exp);
          criteria.add(in);
        List<BankAccount> list = criteria.list();

        for (BankAccount bankAccount : list) {
           // System.out.println(bankAccount);
        	bankAccount.display();
        }

    }
}
