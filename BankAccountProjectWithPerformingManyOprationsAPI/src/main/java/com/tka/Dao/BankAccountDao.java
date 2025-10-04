package com.tka.Dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.Criteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import com.tka.config.hibernateConfig;
import com.tka.entity.BankAccount;

public class BankAccountDao {

    SessionFactory factory = hibernateConfig.getSessionFactory();

    public String createAccount(BankAccount account) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(account);
        tx.commit();
        session.close();
        return "Account Created";
    }

    public List<BankAccount> showAllAccounts() {
        Session session = factory.openSession();
        List<BankAccount> list = session.createQuery("from BankAccount").list();
        session.close();
        return list;
    }

    public String updateAccount(int id, double newBalance) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        BankAccount acc = session.get(BankAccount.class, id);
        if (acc != null) {
            acc.setBalance(newBalance);
            session.update(acc);
            tx.commit();
            session.close();
            return "Account Updated";
        }
        session.close();
        return "Account Not Found";
    }

    public String deleteAccount(int id) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        BankAccount acc = session.get(BankAccount.class, id);
        if (acc != null) {
            session.delete(acc);
            tx.commit();
            session.close();
            return "Account Deleted";
        }
        session.close();
        return "Account Not Found";
    }

    public List<String> getSpecificColumn() {
        Session session = factory.openSession();
        Criteria cr = session.createCriteria(BankAccount.class);
        cr.setProjection(Projections.property("accountHolderName"));
        List<String> list = cr.list();
        session.close();
        return list;
    }

    public List<BankAccount> restrictionExample() {
        Session session = factory.openSession();
        Criteria cr = session.createCriteria(BankAccount.class);
        cr.add(Restrictions.gt("balance", 50000.0));
        List<BankAccount> list = cr.list();
        session.close();
        return list;
    }

    public BankAccount getById(int id) {
        Session session = factory.openSession();
        BankAccount acc = session.get(BankAccount.class, id);
        session.close();
        return acc;
    }

    public Object[] getAggregates() {
        Session session = factory.openSession();

        Criteria cr1 = session.createCriteria(BankAccount.class);
        cr1.setProjection(Projections.rowCount());
        Long count = (Long) cr1.uniqueResult();

        Criteria cr2 = session.createCriteria(BankAccount.class);
        cr2.setProjection(Projections.max("balance"));
        Double max = (Double) cr2.uniqueResult();

        Criteria cr3 = session.createCriteria(BankAccount.class);
        cr3.setProjection(Projections.min("balance"));
        Double min = (Double) cr3.uniqueResult();

        Criteria cr4 = session.createCriteria(BankAccount.class);
        cr4.setProjection(Projections.avg("balance"));
        Double avg = (Double) cr4.uniqueResult();

        Criteria cr5 = session.createCriteria(BankAccount.class);
        cr5.setProjection(Projections.sum("balance"));
        Double sum = (Double) cr5.uniqueResult();

        session.close();
        return new Object[]{count, max, min, avg, sum};
    }
}
