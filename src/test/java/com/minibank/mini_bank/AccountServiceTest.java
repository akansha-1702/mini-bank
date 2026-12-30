package com.minibank.mini_bank;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


class AccountServiceTest {
    AccountRepository repository=mock(AccountRepository.class);
    AccountService service=new AccountService(repository);

    @Test
    public void getByIdReturnsAccount(){
      Account account=new Account("Asha");
      when(repository.findById(1L)).thenReturn(Optional.of(account));
      Account result=service.getById(1L);
      assertEquals("Asha",result.getOwnerName());
    }

    @Test
    public void getByIdReturnsNoAccount(){
        when(repository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(AccountNotFoundException.class,()->service.getById(1L));
    }
}