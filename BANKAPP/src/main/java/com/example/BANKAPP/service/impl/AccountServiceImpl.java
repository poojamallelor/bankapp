package com.example.BANKAPP.service.impl;

// Import necessary classes
import com.example.BANKAPP.dto.AccountDto;          // DTO object used for API communication
import com.example.BANKAPP.entity.Account;          // Entity mapped to DB table
import com.example.BANKAPP.mapper.AccountMapper;    // Converts DTO <-> Entity
import com.example.BANKAPP.respository.AccountRepository; // JPA Repository for DB operations
import com.example.BANKAPP.service.AccountService;  // Interface that defines the service methods
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service   // ✅ Marks this class as a "Service Layer" in Spring
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;  // ✅ JPA Repository injected

    // ✅ Constructor Injection ensures repository dependency is injected automatically
    public AccountServiceImpl(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    // ✅ Create new Account
    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);   // DTO → Entity
        Account savedAccount = accountRepository.save(account);     // Save to DB
        return AccountMapper.mapToAccountDto(savedAccount);         // Entity → DTO
    }

    // ✅ Get Account by ID
    @Override
    public AccountDto getAccountById(Long id) {
        Account account = accountRepository.findById(id)   // Find account in DB
                .orElseThrow(() -> new RuntimeException("Account does not exist")); // If not found, throw error
        return AccountMapper.mapToAccountDto(account);     // Return as DTO
    }

    // ✅ Deposit money into account
    @Override
    public AccountDto deposite(Long id, double amount) {
        Account account = accountRepository.findById(id)   // Find account in DB
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
        account.setBalance(account.getBalance() + amount); // Increase balance
        return AccountMapper.mapToAccountDto(accountRepository.save(account)); // Save updated account + return DTO
    }

    // ✅ Withdraw money from account
    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));

        if(account.getBalance() < amount){  // Check if balance is sufficient
            throw new RuntimeException("Insufficient amount");
        }

        account.setBalance(account.getBalance() - amount); // Deduct amount
        return AccountMapper.mapToAccountDto(accountRepository.save(account)); // Save + return DTO
    }

    // ✅ Get all accounts
    @Override
    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll()                  // Fetch all accounts from DB
                .stream()                                   // Convert List<Account> → Stream
                .map(AccountMapper::mapToAccountDto)        // Convert each Entity → DTO
                .collect(Collectors.toList());              // Collect back into List<DTO>
    }

    // ✅ Delete account by ID
    @Override
    public void deleteAccount(Long id) {
        accountRepository.findById(id)                       // Check if account exists
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
        accountRepository.deleteById(id);                    // Delete account
    }
}
/*Summary of this file:

This is your Service Layer Implementation.

It uses AccountRepository (JPA) for database operations.

It uses AccountMapper to convert between Entity (Account) and DTO (AccountDto).

It handles business logic:

Create Account

Get Account by ID

Deposit money

Withdraw money (with balance check)

Get all accounts

Delete account
What it is: The concrete implementation of AccountService.

What it provides:

Orchestrates:

Fetch from DB → validate → update state → save → map to DTO.

Encodes rules, e.g. “don’t withdraw more than balance.”

Highlights from your code:

Create: DTO → Entity → save → Entity → DTO.

Get by ID: findById or throw (404-ish).

Deposit: fetch → add → save.

Withdraw: fetch → check funds → subtract → save.

Get all: findAll → stream map to DTOs.

Delete: ensure it exists → deleteById.

How it works:

Injected with AccountRepository (constructor injection).

Uses AccountMapper to keep the entity out of controllers.

Improvements to consider:

Rename deposite → deposit.

Add @Transactional to deposit/withdraw methods to make updates atomic.

Validate amounts (must be positive).

Throw typed exceptions instead of RuntimeException and convert to proper HTTP codes.*/