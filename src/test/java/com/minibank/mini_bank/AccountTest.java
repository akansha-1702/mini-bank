package com.minibank.mini_bank;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    public void depositIncreasesBalance(){
    Account account=new Account("Asha");
    account.deposit(new BigDecimal("400"));
    assertEquals(new BigDecimal("400"),account.getBalance());
    }

    @Test
    public void withdrawReducesBalance(){
    Account account=new Account("Ravi");
    account.deposit(new BigDecimal("500"));
    account.withdraw(new BigDecimal("200"));
    assertEquals(new BigDecimal("300"),account.getBalance());
    }

@Test
public void cannotDepositNegativeAmount(){
       Account account=new Account("Ravi");
       assertThrows(IllegalArgumentException.class,()->account.deposit(new BigDecimal("-100")));
}

@Test
public void cannotWithdrawMoreThanBalance(){
        Account account=new Account("Asha");
        account.deposit(new BigDecimal("100"));
        assertThrows(IllegalArgumentException.class,()->account.withdraw(new BigDecimal("200")));
        assertEquals(new BigDecimal("100"),account.getBalance());

}


}