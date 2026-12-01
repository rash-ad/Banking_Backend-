package edu.icet.ecom.controller;

import edu.icet.ecom.model.Account;
import edu.icet.ecom.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/account")
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/getAccount")
    public List<Account> getAccount() {
        return accountService.getAccount();


    }
    @PostMapping("/createAccount")
    public Account createAccount(Account account){
        return accountService.createAccount(account);
    }




}
