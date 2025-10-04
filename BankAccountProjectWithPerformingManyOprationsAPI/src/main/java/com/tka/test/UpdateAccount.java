package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.BankAccount;
import com.tka.config.hibernateConfig;

public class UpdateAccount {
    public static void main(String[] args) {
        // Get SessionFactory and Session
        SessionFactory factory = hibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        // Begin transaction
      //  Transaction tr = session.beginTransaction();

        // Load account by primary key
        BankAccount account = session.get(BankAccount.class, "1005"); // replace with actual accNo
       session.update(session);
      //  if (account != null) {
            // Update fields
         //   account.setAccHolderName("Rohit");
         //   account.setBalance(10000);

            // No need to call session.update() if object is persistent
           // System.out.println("✅ Account updated successfully!");
      //  } else {
     ///       System.out.println("⚠️ No account found with given account number!");
     //   }

        // Commit transaction and close session
      //  tr.commit();
       
    }
}
