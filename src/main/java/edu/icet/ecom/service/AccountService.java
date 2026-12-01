package edu.icet.ecom.service;

import edu.icet.ecom.model.Account;

import java.util.List;

public interface AccountService {
    List<Account> getAccount();

    Account createAccount(Account account);
}
