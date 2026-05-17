package com.example.BANKAPP.dto;

public class AccountDto {
    private Long id;
    private String accountHolderName;
    private Double balance;

    // ✅ No-args constructor
    public AccountDto() {}

    // ✅ All-args constructor
    public AccountDto(Long id, String accountHolderName, Double balance) {
        this.id = id;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // ✅ Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccountHolderName() { return accountHolderName; }
    public void setAccountHolderName(String accountHolderName) { this.accountHolderName = accountHolderName; }

    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
}
/*Concepts:

DTO → Used to send/receive data between client and server (without exposing entity directly).

Keeps API responses clean and secure.
What it is: A Data Transfer Object used in requests & responses.

What it provides:

Decouples your API shape from the DB schema (security, flexibility).

This is the object Jackson (JSON library) serializes/deserializes.

How it works:

Controller methods accept/return AccountDto.

You never expose Entities directly—this is safer and more stable for clients.

Tip: You can add validation annotations here later, e.g. @NotBlank, @Positive*/