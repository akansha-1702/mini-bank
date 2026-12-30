package com.minibank.mini_bank;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;


@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account create(String ownerName){
     Account account=new Account(ownerName);
     return repository.save(account);
    }

    public Account getById(Long id){
       return repository.findById(id).orElseThrow(()-> new AccountNotFoundException(id));
    }

    public Account deposit(Long id,BigDecimal amount){
        Account account=getById(id);
        if(account!=null){
            account.deposit(amount);
            repository.save(account);
        }
       return  account;
    }

    public Account withdraw(Long id, BigDecimal amount){
        Account account=getById(id);
        if(account!=null){
                account.withdraw(amount);
                repository.save(account);
            }
        return  account;
    }

    @Transactional
    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        Account fromAccount=getById(fromId);
        Account toAccount=getById(toId);
        if(fromAccount!=null && toAccount!=null){
            fromAccount.withdraw(amount);
            repository.save(fromAccount);
            toAccount.deposit(amount);
            repository.save(toAccount);
        }

    }
}
