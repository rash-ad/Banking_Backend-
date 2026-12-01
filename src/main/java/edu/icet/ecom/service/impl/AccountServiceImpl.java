package edu.icet.ecom.service.impl;

import edu.icet.ecom.model.Account;
import edu.icet.ecom.repository.AccountRepository;
import edu.icet.ecom.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor

public class AccountServiceImpl implements AccountService {

    private  final AccountRepository accountRepository;

    @Override
    public List<Account> getAccount(){
        return accountRepository.findAll();

    }

    @Override
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }
}
