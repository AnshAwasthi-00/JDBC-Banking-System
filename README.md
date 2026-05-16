# JDBC Banking System

A simple banking system built using Java, JDBC, and MySQL.

## Features
- Create Account
- Deposit Money
- Withdraw Money
- Update Account
- Delete Account
- Display Accounts

## Technologies Used
- Java
- JDBC
- MySQL

## Database Table

```sql
CREATE TABLE users(
    acc_no INT PRIMARY KEY,
    user_name VARCHAR(50),
    user_password VARCHAR(50),
    balance DOUBLE
);
```

## Run the Project
1. Create the MySQL database
2. Update MySQL username/password in `DBConnection.java`
3. Run `Main.java`

## Author
Ansh Awasthi
