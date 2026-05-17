package com.example.BANKAPP;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication   // ✅ tells Spring Boot: "This is the main application"
public class BankappApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankappApplication.class, args);
		// ✅ Starts embedded Tomcat server
		// ✅ Runs the Spring container (IoC) to manage all beans (services, controllers, etc.)
	}
	/*What it is: Your main method with @SpringBootApplication.

What it provides:

Boots the app, starts embedded Tomcat on port 8080.

Triggers component scanning under com.example.BANKAPP to discover @RestController, @Service, @Repository, etc.

Enables auto-configuration (datasource, JPA, Jackson, MVC).

How it works:

SpringApplication.run(...) builds the Spring ApplicationContext (the IoC container).

Beans are created and dependencies injected (constructor injection in your code).
Entity → DB Table

Repository → Queries DB

DTO → Safe data transfer

Mapper → Converts between Entity & DTO

Service → Business logic

Controller → Handles requests/responses

Application → Runs everything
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

Same pattern, but service checks insufficient funds and throws if needed.

What each file “provides” to the app (cheat sheet)

application.properties → DB + JPA setup, logging, dialect.

BankappApplication → boots Spring, scans components, starts server.

Account (Entity) → table mapping & schema source for Hibernate.

AccountDto (DTO) → API contract (safe payloads in/out).

AccountMapper → translation layer (Entity ↔ DTO).

AccountRepository → persistence API (CRUD without SQL).

AccountService → business use-case contract.

AccountServiceImpl → business logic implementation.

AccountController → REST endpoints (HTTP in/out).*/


}
