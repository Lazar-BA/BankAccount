package net.vujovic.BankAccount.service.AccountServiceImpl;

import net.vujovic.BankAccount.entity.Account;
import net.vujovic.BankAccount.exception.AccNotFoundException;
import net.vujovic.BankAccount.repository.AccountRepo;
import net.vujovic.BankAccount.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepo accRepo;

    public AccountServiceImpl(AccountRepo accRepo) {
        this.accRepo = accRepo;
    }

    @Override
    public Account saveAcc(Account acc) {
        return accRepo.save(acc);
    }

    @Override
    public List<Account> getAllAccs() {
        return accRepo.findAll();
    }

    @Override
    public Account getAccById(long id) {
        return accRepo.findById(id).orElseThrow(() -> new AccNotFoundException("Account","id",id));
    }

    @Override
    public Account updateAccById(long id, Account account) {
        Account excistingAcc=accRepo.findById(id).orElseThrow(()-> new AccNotFoundException("Account","id",id));

        excistingAcc.setFirstName(account.getFirstName());
        excistingAcc.setLastName(account.getLastName());
        excistingAcc.setEmail(account.getEmail());

        accRepo.save(excistingAcc);

        return excistingAcc;
    }

    @Override
    public void dellAccById(long id) {
        Account excistingAcc=accRepo.findById(id).orElseThrow(()-> new AccNotFoundException("Account","id",id));
        accRepo.deleteById(id);
    }
}
