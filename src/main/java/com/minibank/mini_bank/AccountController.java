package com.minibank.mini_bank;

import org.springframework.web.bind.annotation.*;

@RestController
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/accounts")
    public Account create(@RequestBody CreateAccountRequest accountRequest){
        return accountService.create(accountRequest.getOwnerName());
    }

    @GetMapping("/accounts/{id}")
    public Account getById(@PathVariable Long id){
        return accountService.getById(id);
    }


    @PostMapping("/accounts/{id}/deposit")
    public Account deposit(@PathVariable Long id,@RequestBody DepositRequest depositRequest){
        return accountService.deposit(id,depositRequest.getAmount());
    }

    @PostMapping("/accounts/{id}/withdraw")
    public Account withdraw(@PathVariable Long id, @RequestBody DepositRequest depositRequest){
        return accountService.withdraw(id,depositRequest.getAmount());
    }

    @PostMapping("/accounts/transfer")
    public void transfer(@RequestBody TransferRequest transferRequest ){
        accountService.transfer(transferRequest.getFromId(), transferRequest.getToId(), transferRequest.getAmount());
    }

}
