CREATE DATABASE bank_db;
USE bank_db;

-- Table 1: Accounts
CREATE TABLE accounts (
    acc_no INT PRIMARY KEY,
    name VARCHAR(100),
    balance INT DEFAULT 0
);

-- Table 2: Transactions
CREATE TABLE transactions (
    txn_id INT AUTO_INCREMENT PRIMARY KEY,
    acc_no INT,
    txn_type VARCHAR(20),
    amount INT,
    txn_date DATE,
    FOREIGN KEY (acc_no) REFERENCES accounts(acc_no)
);

-- Sample Insertions
INSERT INTO accounts (acc_no, name, balance)
VALUES
(1001, 'Sahithi Rao', 8500),
(1002, 'Aarav Kumar', 12000),
(1003, 'Rohit Sharma', 5000),
(1004, 'Meera Joshi', 15000),
(1005, 'Karthik Reddy', 3000);
INSERT INTO transactions (acc_no, txn_type, amount, txn_date)
VALUES
(1001, 'DEPOSIT', 2000, '2025-01-10'),
(1001, 'WITHDRAW', 500, '2025-01-15'),

(1002, 'DEPOSIT', 3000, '2025-01-12'),
(1002, 'WITHDRAW', 1000, '2025-01-18'),

(1003, 'DEPOSIT', 1500, '2025-01-09'),
(1003, 'WITHDRAW', 700, '2025-01-20'),

(1004, 'DEPOSIT', 5000, '2025-01-07'),
(1004, 'WITHDRAW', 2000, '2025-01-22'),

(1005, 'DEPOSIT', 1000, '2025-01-05');

