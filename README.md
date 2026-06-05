# Banking System — Java Project

A menu-driven console-based Banking System built using Core Java.
This project simulates basic banking operations like deposit, withdrawal, transfer, and balance check.

---

## Features

- View all accounts
- Create new account
- Deposit money
- Withdraw money
- Transfer money between accounts
- Check account balance
- Exception handling for invalid operations (negative amount, insufficient balance)

---

## Technologies Used

- Java (Core Java)
- OOP Concepts (Class, Object, Constructor, Encapsulation)
- Exception Handling (try-catch, throw)
- Collections (ArrayList)
- Scanner (User Input)

---

## Concepts Covered

| Concept | Where Used |
|--------|------------|
| Class & Object | `BankAccount` class |
| Constructor | Initializes account with name, number, balance |
| Encapsulation | `private` variables with getters |
| Exception Handling | Invalid deposit, withdrawal, insufficient balance |
| ArrayList | Stores all bank accounts |
| Switch-case | Menu driven choices |
| While loop | Keeps menu running until exit |

---

## How to Run

1. Make sure Java is installed on your system
2. Open terminal in the `src` folder
3. Compile:
```
javac BankAccount.java BankingSystem.java
```
4. Run:
```
java BankingSystem
```

---

## Demo Accounts (Pre-loaded)

| Account Number | Name | Balance |
|---------------|------|---------|
| ACC001 | Rahul Sharma | Rs. 10,000 |
| ACC002 | Priya Singh | Rs. 6,000 |

---

## Project Structure

```
BankingSystem/
│
└── src/
    ├── BankAccount.java       # Blueprint for each bank account
    ├── BankingSystem.java     # Main class with menu and operations
    └── README.md              # Project documentation
```

---
