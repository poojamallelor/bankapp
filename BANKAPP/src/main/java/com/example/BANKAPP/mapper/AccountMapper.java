package com.example.BANKAPP.mapper;

import com.example.BANKAPP.dto.AccountDto;   // Import DTO class
import com.example.BANKAPP.entity.Account;   // Import Entity class

// Mapper class is used to convert between Entity and DTO.
// This keeps DB layer (Entity) separate from API layer (DTO).
public class AccountMapper {

    // Converts Account Entity -> AccountDto
    // Used when sending data to the client (REST API response).
    public static AccountDto mapToAccountDto(Account account) {
        // Create a new AccountDto object from Account entity fields
        return new AccountDto(
                account.getId(),                 // Copy account ID
                account.getAccountHolderName(),  // Copy account holder name
                account.getBalance()             // Copy account balance
        );
    }

    // Converts AccountDto -> Account Entity
    // Used when saving data into the database (from REST API request).
    public static Account mapToAccount(AccountDto accountDto) {
        // Create a new Account entity object from DTO fields
        return new Account(
                accountDto.getId(),                 // Copy account ID
                accountDto.getAccountHolderName(),  // Copy account holder name
                accountDto.getBalance()             // Copy account balance
        );
    }
}

/*This is a **very important Spring Boot design question** 👌 Let me explain step by step, super simple:

---

### 1. You already have `Account` (Entity)

* `Account` is your **Entity class**.
* It is directly mapped to your **database table** (via JPA/Hibernate).
* Example: If you have an `account` table in MySQL, the `Account` entity is the Java representation of that table.

So → `Account` = **Database world**

---

### 2. Why do we need `AccountDto` then?

👉 Entity classes are **not good to directly expose to the outside world** (API, frontend). Here’s why:

* **Security**: Your entity may have sensitive fields (like passwords, internal IDs) that should never be sent to the frontend.
* **Flexibility**: Sometimes, your API needs to return extra fields or fewer fields than what is in the database.
* **Stability**: If you change your database schema, you don’t want your API response to suddenly break for all clients.

So → `AccountDto` = **API world** (what you send/receive in requests & responses).

---

### 3. Why do we need a Mapper?

Now the problem:

* Database talks in **Entities (`Account`)**.
* API talks in **DTOs (`AccountDto`)**.

They are different, so we need a way to **convert one to another**.
That’s where `AccountMapper` comes in:

* `Account` → `AccountDto` (when sending data to frontend).
* `AccountDto` → `Account` (when saving data from frontend to DB).

---

### 4. Example Flow

Let’s say you create a new account via API:

#### (Step 1) Frontend sends request (JSON body):

```json
{
  "accountHolderName": "Pooja",
  "balance": 5000
}
```

#### (Step 2) Controller receives it as `AccountDto`:

```java
@PostMapping
public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto) {
    return new ResponseEntity<>(accountService.addAccount(accountDto), HttpStatus.CREATED);
}
```

#### (Step 3) Service converts DTO → Entity:

```java
Account account = AccountMapper.mapToAccount(accountDto);
accountRepository.save(account);
```

#### (Step 4) DB saves the `Account` entity.

#### (Step 5) Service converts Entity → DTO:

```java
return AccountMapper.mapToAccountDto(account);
```

#### (Step 6) Response sent back to frontend:

```json
{
  "id": 1,
  "accountHolderName": "Pooja",
  "balance": 5000
}
```

---

✅ **Summary in one line**:

* `Account` = Database object (Entity)
* `AccountDto` = API object (Data Transfer Object)
* `Mapper` = Bridge between DB world and API world

---

Do you want me to **open your Account.java, AccountDto.java, and AccountMapper.java files** and explain each line with this flow in mind?
) AccountMapper.java — DTO ↔ Entity conversion

What it is: A simple utility with two static methods.

What it provides:

Converts DTO → Entity (before saving).

Converts Entity → DTO (before returning responses).

How it works:

Called by your Service layer right before/after repository calls.

Keeps concerns clean (API world vs DB world).

Alternatives: libraries like MapStruct or ModelMapper can generate mappers automatically.

*/