package com.vti.service.interfaces;
import com.vti.entity.Account;
import java.util.List;
import java.util.Optional;

public interface IAccountService {
    List<Account> getAllAccounts();
    Optional<Account> getAccountById(Integer id);
    Account createAccount(Account account);
    Account updateAccount(Account account);
    void deleteAccount(Integer id);
}
