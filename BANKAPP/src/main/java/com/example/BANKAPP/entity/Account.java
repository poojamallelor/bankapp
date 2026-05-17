package com.example.BANKAPP.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity                       // ✅ Marks this class as a DB table
@Table(name = "accounts")     // ✅ Table name in DB
public class Account {

    @Id                                         // ✅ Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // ✅ Auto-increment ID
    private Long id;

    private String accountHolderName;   // ✅ Column for account holder name
    private Double balance;             // ✅ Column for balance

    // ✅ Default constructor
    public Account() {}

    // ✅ Parameterized constructor
    public Account(Long id, String accountHolderName, Double balance) {
        this.id = id;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // ✅ Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccountHolderName() { return accountHolderName; }
    public void setAccountHolderName(String accountHolderName) { this.accountHolderName = accountHolderName; }

    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
}
/*Concepts:

@Entity → Tells Hibernate to map this class to a DB table.

@Id → Primary key.

@GeneratedValue → Auto increments the ID.

Fields → Represent columns in the table.
How it works:

On startup, Hibernate sees this class and (with ddl-auto=update) creates/updates table accounts.

During requests, Hibernate maps Java objects ↔ rows automatically.
What it provides:

Defines the schema for accounts (table name) and columns (fields).

Hibernate uses it to generate SQL (insert, update, select).
What is JPA?

JPA (Java Persistence API) is just a specification (like a set of rules or an interface) that defines how Java objects (Entities) should be stored, updated, and retrieved from a database.

JPA itself does not provide implementation → it only gives the guidelines.

Think of JPA as a blueprint.

✅ Example:
When you use @Entity, @Id, @Table, etc. → you are writing JPA annotations.
They just say what to do, not how to do it.

🔹 What is Hibernate?

Hibernate is an implementation of JPA (a framework that follows the JPA rules).
It actually does the real work of converting Java objects into database tables and SQL queries.

Hibernate is a JPA provider.

Hibernate gives extra features that are not in JPA (like caching, better query options, criteria API).

✅ Example:
When your app runs and you save an Account entity, Hibernate generates the SQL like:

INSERT INTO accounts (id, accountHolderName, balance) VALUES (?, ?, ?);
*/