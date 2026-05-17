package com.example.BANKAPP.controller;
// Package name - organizes this class inside your project structure

import com.example.BANKAPP.dto.AccountDto;
// Importing AccountDto (Data Transfer Object) to handle account data safely across layers

import com.example.BANKAPP.service.AccountService;
// Importing AccountService - contains the business logic

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
// Spring classes to send HTTP responses with proper status codes

import org.springframework.web.bind.annotation.*;
// Importing annotations like @RestController, @RequestMapping, @GetMapping, etc.

import java.util.List;
import java.util.Map;
// Utility classes - List to hold multiple accounts, Map for key-value request bodies


// Marks this class as a REST controller that handles HTTP requests & returns JSON
@RestController

// Base URL for all endpoints in this controller
@RequestMapping("/api/accounts")
public class AccountController {

    // Service layer object (business logic). Spring will inject it automatically.
    private AccountService accountService;

    // Constructor Injection (recommended way to inject dependencies)
    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    // ------------------- Create Account -------------------
    @PostMapping
    // Accepts JSON AccountDto from request body, creates account, returns response with CREATED status
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

    // ------------------- Get Account by ID -------------------
    @GetMapping("/{id}")  // Example: GET http://localhost:8080/api/accounts/5
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id) {
        AccountDto accountDto = accountService.getAccountById(id); // fetch from service
        return ResponseEntity.ok(accountDto); // return 200 OK with account details
    }

    // ------------------- Deposit -------------------
    @PutMapping("/{id}/deposit") // Example: PUT http://localhost:8080/api/accounts/4/deposit
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id,
                                              @RequestBody Map<String, Double> request ){
        // Extract amount from JSON body { "amount": 500.0 }
        Double amount = request.get("amount");

        // Call service layer to perform deposit
        AccountDto accountDto = accountService.deposite(id, amount);

        // Return updated account details
        return ResponseEntity.ok(accountDto);
    }

    // ------------------- Withdraw -------------------
    @PutMapping("/{id}/withdraw") // Example: PUT http://localhost:8080/api/accounts/4/withdraw
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id,
                                               @RequestBody Map<String, Double> request ){
        Double amount = request.get("amount");
        AccountDto accountDto = accountService.withdraw(id, amount);
        return ResponseEntity.ok(accountDto);
    }

    // ------------------- Get All Accounts -------------------
    @GetMapping("/") // Example: GET http://localhost:8080/api/accounts/
    public ResponseEntity<List<AccountDto>> getAllAccounts() {
        List<AccountDto> accounts = accountService.getAllAccounts(); // fetch list
        return new ResponseEntity<>(accounts, HttpStatus.OK);
    }

    // ------------------- Delete Account -------------------
    @DeleteMapping("/{id}") // Example: DELETE http://localhost:8080/api/accounts/3
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id); // call service to delete
        return ResponseEntity.ok("Account is deleted successfully"); // return success message
    }
}
/*What it is: The web layer. Turns HTTP requests into service calls and returns JSON.

What it provides (your endpoints):

POST /api/accounts → create account

GET /api/accounts/{id} → get single account

PUT /api/accounts/{id}/deposit → deposit money

PUT /api/accounts/{id}/withdraw → withdraw money

GET /api/accounts/ → list all accounts

DELETE /api/accounts/{id} → delete account

Key annotations:

@RestController → controller that returns JSON bodies.

@RequestMapping("/api/accounts") → base path.

@PostMapping, @GetMapping, @PutMapping, @DeleteMapping → HTTP verbs.

@RequestBody → JSON ↔ DTO (Jackson).

@PathVariable → pulls {id} from the URL.

ResponseEntity → lets you set HTTP status codes (e.g., 201 CREATED on create).

How it works:

The controller is thin; it delegates to AccountService.

It does not know about JPA or Hibernate—only about DTOs and service methods.

Small improvement: instead of Map<String, Double> for deposit/withdraw, use a typed request model, e.g.

public record AmountRequest(@NotNull @Positive Double amount) {}

How everything connects (runtime flow)
0) Startup

BankappApplication runs → Tomcat on 8080.

Spring scans com.example.BANKAPP and creates beans:

AccountController, AccountServiceImpl, AccountRepository (proxy), etc.

From application.properties:

Datasource + JPA/Hibernate boot.

Hibernate updates schema from @Entity classes.

1) Example: Create Account

HTTP POST /api/accounts with JSON body → Controller method.

Jackson deserializes JSON → AccountDto.

Controller calls service.createAccount(dto).

Service: DTO → Entity → repository.save(entity) → Entity → DTO.

Controller returns 201 CREATED with the DTO; Jackson serializes DTO → JSON.

2) Example: Deposit

HTTP PUT /api/accounts/{id}/deposit with { "amount": 1200 }.

Controller extracts id + amount → service.deposi(t)e.

Service: findById → update balance → save → map to DTO.

Controller returns 200 OK with updated account JSON.

3) Example: Withdraw

Same pattern, but service checks insufficient funds and throws if needed.*/
