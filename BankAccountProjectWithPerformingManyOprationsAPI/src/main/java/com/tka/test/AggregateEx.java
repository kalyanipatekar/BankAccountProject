package com.tka.test;

import java.util.List;
import org.hibernate.Criteria; 
import org.hibernate.Session; 
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Projections; 
import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

public class AggregateEx {
    public static void main(String[] args) {
        SessionFactory sf = hibernateConfig.getSessionFactory();
        Session session = sf.openSession(); 
        Criteria criteria = session.createCriteria(BankAccount.class);
        criteria.setProjection(Projections.max("balance"));
        List<?> list = criteria.list();
        double value = ((Number) list.get(0)).doubleValue();
        System.out.println(value);
        session.close();
        sf.close();
    }
}
