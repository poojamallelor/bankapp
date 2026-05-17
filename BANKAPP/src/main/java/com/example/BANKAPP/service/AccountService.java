package com.example.BANKAPP.service;

import com.example.BANKAPP.dto.AccountDto;
import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);  // ✅ Create
    AccountDto getAccountById(Long id);               // ✅ Read
    AccountDto deposite(Long id,double amount);       // ✅ Deposit
    AccountDto withdraw(Long id,double amount);       // ✅ Withdraw
    List<AccountDto> getAllAccounts();                // ✅ Get all
    void deleteAccount(Long id);                      // ✅ Delete
}
/*Interface defines methods (blueprint).

Keeps code loose-coupled.

Implementation is in AccountServiceImpl.
What it is: The use-case boundary for your domain logic.

What it provides:

A clear API for your business operations:

createAccount

getAccountById

deposit (your code names it deposite)

withdraw

getAllAccounts

deleteAccount

How it works:

Controllers depend on the interface (not the impl), keeping things loosely coupled and testable.*/