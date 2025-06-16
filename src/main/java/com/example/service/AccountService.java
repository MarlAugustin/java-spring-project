package com.example.service;

import java.util.Optional;

import javax.naming.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import com.example.repository.MessageRepository;

@Service
public class AccountService {

    private AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public Account accountDoesNotExists(String username)
    {
        return accountRepository.findByUsername(username).get();
    }

    public Account getAccountById(int id){
        return accountRepository.getById(id);
    }

    public Account registration(String username, String password){
        Account account = new Account(username,password);
        accountRepository.save(account);
        return accountRepository.findByUsernameAndPassword(username, password).get();
    }

    public Account login(String username, String password) throws AuthenticationException{
        return accountRepository.findByUsernameAndPassword(username, password).get();
    }
}
