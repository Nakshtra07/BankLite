#  BankLite – Simple Banking System

##  Problem Statement

Many users in small towns and rural areas find modern banking apps complex and difficult to use. This project aims to provide a simple, console-based banking system that focuses only on essential operations.

---

##  Solution

BankLite is a lightweight Java application that allows users to:

* Create accounts
* Deposit and withdraw money
* Check balance
* View transaction history
* Secure access using PIN

---

##  Features

* Simple menu-driven interface
* PIN-based authentication
* Transaction tracking
* File-based data persistence

---

##  Concepts Used

* Object-Oriented Programming (OOP)
* File Handling
* Collections (ArrayList)
* Exception Handling

---

##  How to Run

```id="8s7b3k"
cd src
javac main/Main.java
java main.Main
```

---

##  Project Structure

```id="3v7l3n"
model/   → Account classes
service/ → Business logic
util/    → File handling
main/    → Entry point
```

---

##  Future Scope

* GUI (Java Swing)
* Mobile app version
* Integration with real banking APIs

---

##  Author

Nakshatra Prajapati
24BAI10430


##  UML Diagram

                ┌────────────────────┐
                │     Account        │
                ├────────────────────┤
                │ - accountNumber:int│
                │ - name:String      │
                │ - pin:int          │
                │ - balance:double   │
                │ - transactions:List│
                ├────────────────────┤
                │ + deposit()        │
                │ + withdraw()       │
                │ + validatePin()    │
                │ + showTransactions()│
                └─────────▲──────────┘
                          │
        ┌─────────────────┴─────────────────┐
        │                                   │
┌────────────────────┐            ┌────────────────────┐
│  SavingsAccount    │            │  CurrentAccount    │
├────────────────────┤            ├────────────────────┤
│ (inherits Account) │            │ (inherits Account) │
├────────────────────┤            ├────────────────────┤
│ + withdraw()       │            │ + withdraw()       │
└────────────────────┘            └────────────────────┘


                ┌────────────────────┐
                │       Bank         │
                ├────────────────────┤
                │ - accounts:List    │
                ├────────────────────┤
                │ + addAccount()     │
                │ + findAccount()    │
                │ + getAccounts()    │
                └─────────▲──────────┘
                          │
                          │ uses
                          │
                ┌────────────────────┐
                │     FileUtil       │
                ├────────────────────┤
                │ + saveAccounts()   │
                │ + loadAccounts()   │
                └────────────────────┘


                ┌────────────────────┐
                │       Main         │
                ├────────────────────┤
                │ + main()           │
                └────────────────────┘