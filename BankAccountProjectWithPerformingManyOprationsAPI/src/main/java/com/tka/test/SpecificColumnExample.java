package com.tka.test;


	import org.hibernate.Session;
	import org.hibernate.SessionFactory;
	import org.hibernate.Transaction;
	import org.hibernate.Criteria;
	import org.hibernate.criterion.ProjectionList;
	import org.hibernate.criterion.Projections;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

import java.util.List;

	public class SpecificColumnExample {

	    public static void main(String[] args) {
	        // Get SessionFactory (assume you have a working hibernateConfig)
	        SessionFactory sf = hibernateConfig.getSessionFactory();
	        Session session = sf.openSession();
	        
	        try {
	            // Create Criteria for BankAccount class
	            Criteria criteria = session.createCriteria(BankAccount.class);
	            
	            // Define the columns you want
	            ProjectionList projectionList = Projections.projectionList();
	            projectionList.add(Projections.property("accountNumber"));
	            projectionList.add(Projections.property("accountHolderName"));
	            projectionList.add(Projections.property("balance"));
	            
	            criteria.setProjection(projectionList);

	            // Fetch results
	            @SuppressWarnings("unchecked")
	            List<Object[]> list = criteria.list();

	            // Loop through and print results
	            for (Object[] row : list) {
	                System.out.println("Account Number: " + row[0]);
	                System.out.println("Account Holder Name: " + row[1]);
	                System.out.println("Balance: " + row[2]);
	                System.out.println("-------------------------");
	            }
	        } finally {
	            session.close();
	            sf.close();
	        }
	    }
	}


