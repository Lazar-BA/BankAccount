package net.vujovic.BankAccount.repository;

import net.vujovic.BankAccount.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepo extends JpaRepository<Account, Long> {}