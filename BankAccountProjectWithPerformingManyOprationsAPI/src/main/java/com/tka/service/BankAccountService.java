package com.tka.service;

import java.util.List;

import com.tka.Dao.BankAccountDao;
import com.tka.entity.BankAccount;

public class BankAccountService {

    BankAccountDao dao = new BankAccountDao();

    public String createAccount(BankAccount account) {
        return dao.createAccount(account);
    }

    public List<BankAccount> showAllAccounts() {
        return dao.showAllAccounts();
    }

    public String updateAccount(int id, double newBalance) {
        return dao.updateAccount(id, newBalance);
    }

    public String deleteAccount(int id) {
        return dao.deleteAccount(id);
    }

    public List<String> getSpecificColumn() {
        return dao.getSpecificColumn();
    }

    public List<BankAccount> restrictionExample() {
        return dao.restrictionExample();
    }

    public BankAccount getById(int id) {
        return dao.getById(id);
    }

    public Object[] getAggregates() {
        return dao.getAggregates();
    }
}
