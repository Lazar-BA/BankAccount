package net.vujovic.BankAccount.service;

import net.vujovic.BankAccount.entity.Account;

import java.util.List;

public interface AccountService {
    Account saveAcc(Account acc);
    List<Account> getAllAccs();
    Account getAccById(long Id);
    Account updateAccById(long Id, Account account);
    void dellAccById(long Id);
}