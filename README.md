# Banking Management System

A console-based Banking Management System built with Java, demonstrating core banking operations and object-oriented programming principles.

## 📋 Project Overview

This project simulates a basic banking system where users can create accounts, perform transactions, and manage their banking activities through a command-line interface.

## ✨ Features

- **Account Management**
  - Create new bank accounts with unique account numbers
  - Secure PIN-based authentication
  - Minimum balance requirement (₹1000)

- **Banking Operations**
  - Deposit money
  - Withdraw money (with minimum balance validation)
  - Check account balance
  - View transaction history

- **Administrative Features**
  - View all accounts
  - Account status tracking (Active/Blocked)

## 🛠️ Technologies Used

- **Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **Data Structures:** ArrayList
- **Input:** Scanner class

## 📁 Project Structure

```
Banking Management System/
│
├── Account.java          # Account entity with balance and transaction management
├── BankService.java      # Service layer for account operations
├── Transaction.java      # Transaction record entity
├── Main.java            # Main application entry point with menu system
└── README.md            # Project documentation
```

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Command Prompt or Terminal access

### Steps to Execute

1. **Navigate to the project directory:**
   ```bash
   cd "C:\Users\DELL\Banking Management System"
   ```

2. **Compile all Java files:**
   ```bash
   javac *.java
   ```

3. **Run the application:**
   ```bash
   java Main
   ```

## 📖 How to Use

### Main Menu Options

1. **Create Account**
   - Enter your name
   - Set a 4-digit PIN
   - Deposit initial balance (minimum ₹1000)
   - Receive a unique account number

2. **Login**
   - Enter your account number
   - Enter your PIN
   - Access your account dashboard

3. **View All Accounts**
   - See all registered accounts with their details

4. **Exit**
   - Close the application

### After Login

- **Deposit:** Add money to your account
- **Withdraw:** Remove money (maintains ₹1000 minimum balance)
- **Check Balance:** View current balance
- **Transaction History:** See all deposits and withdrawals
- **Logout:** Return to main menu

## 💡 Key Concepts Demonstrated

- **Encapsulation:** Private fields with public getters
- **ArrayList:** Dynamic storage for accounts and transactions
- **Object Creation:** Account and Transaction objects
- **Validation:** Minimum balance and authentication checks
- **Menu-driven Interface:** User-friendly navigation
- **Random Number Generation:** Unique account numbers

## 🔒 Security Features

- PIN-based authentication
- Account status validation before login
- Minimum balance enforcement

## 📊 Sample Usage

```
---- BANKING MANAGEMENT SYSTEM ----
1. Create Account
2. Login
3. View All Accounts
4. Exit
Enter choice: 1

Enter Name: John Doe
Set 4-digit PIN: 1234
Enter Initial Balance (>=1000): 5000
Account Created Successfully!
Your Account Number: 456789
```

## 🎓 Learning Outcomes

This project helped me understand:
- Object-oriented design principles
- Console-based application development
- Data validation and error handling
- User authentication systems
- Transaction management
- Java collections framework


---
