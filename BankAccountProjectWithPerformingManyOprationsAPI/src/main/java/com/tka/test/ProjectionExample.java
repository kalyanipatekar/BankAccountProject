package com.tka.test;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.PropertyProjection;
import org.hibernate.criterion.Projections;

import com.tka.config.BankAccount;
public class ProjectionExample {
public static void main(String[] args) {
		 SessionFactory factory = new Configuration().configure().buildSessionFactory();
		        Session session = factory.openSession();

		        Criteria criteria = session.createCriteria(BankAccount.class);

		        PropertyProjection holderName = Projections.property("accountHolderName");
		        PropertyProjection balance = Projections.property("balance");

		        ProjectionList projectionList = Projections.projectionList();
		        projectionList.add(holderName);
		        projectionList.add(balance);

		        criteria.setProjection(projectionList);

		        List<Object[]> list = criteria.list();

		        for (Object[] objects : list) {
		            System.out.print(objects[0] + "\t");
		            System.out.println(objects[1]);
		        }

		        session.close();
		        factory.close();
		    }
		


	}


