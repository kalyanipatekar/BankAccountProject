package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Criteria;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

import java.util.List;

public class SpecificColumnExample2 {

    public static void main(String[] args) {
        // Get SessionFactory
        SessionFactory sf = hibernateConfig.getSessionFactory();
        Session session = sf.openSession();

        // Create Criteria
        Criteria criteria = session.createCriteria(BankAccount.class);

        // Specify the columns you want
        ProjectionList projectionList = Projections.projectionList();
        projectionList.add(Projections.property("accountHolderName"));
        projectionList.add(Projections.property("balance"));
        criteria.setProjection(projectionList);

        // Execute query
        List<Object[]> list = criteria.list();

        // Print results
        for (Object[] row : list) {
            System.out.println("Account Holder Name: " + row[0]);
            System.out.println("Balance: " + row[1]);
            System.out.println("-------------------------");
        }

        
    }
}
