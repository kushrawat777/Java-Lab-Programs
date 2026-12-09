CREATE DATABASE IF NOT EXISTS java_lab;
USE java_lab;

CREATE TABLE IF NOT EXISTS Student (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(100),
    marks DOUBLE
);

CREATE TABLE IF NOT EXISTS BankAccount (
    id INT PRIMARY KEY,
    balance DOUBLE NOT NULL
);

INSERT INTO BankAccount(id, balance) VALUES (1, 5000.0)
ON DUPLICATE KEY UPDATE balance = balance;
INSERT INTO BankAccount(id, balance) VALUES (2, 3000.0)
ON DUPLICATE KEY UPDATE balance = balance;
