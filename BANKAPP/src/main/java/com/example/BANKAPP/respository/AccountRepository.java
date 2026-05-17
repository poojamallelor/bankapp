package com.example.BANKAPP.respository;

import com.example.BANKAPP.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository   // ✅ Marks as Data Access Layer
public interface AccountRepository extends JpaRepository<Account, Long> {
    // ✅ JpaRepository gives CRUD methods:
    // save(), findById(), findAll(), deleteById(), etc.
}
/*📝 Concepts:

JpaRepository<Account, Long> →

Account = entity type.

Long = primary key type.

Spring Data JPA generates DB queries automatically.
interface

What it is: An interface extending JpaRepository<Account, Long>.

What it provides:

Ready-made CRUD methods: save, findById, findAll, deleteById, …

Ability to add derived queries later, e.g. findByAccountHolderName(String name).

How it works:

Spring Data generates a proxy implementation at runtime.

Repository methods are transactional under the hood (read-only by default; write methods override it).*/