CREATE DATABASE IF NOT EXISTS client_management_db;
USE client_management_db;

CREATE TABLE IF NOT EXISTS clients (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    income DECIMAL(18, 2) NOT NULL,
    investment_amount DECIMAL(18, 2) NOT NULL,
    risk_preference VARCHAR(20) NOT NULL,
    risk_level VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS audit_logs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    action_type VARCHAR(20) NOT NULL,
    client_id BIGINT NOT NULL,
    action_description VARCHAR(255) NOT NULL,
    timestamp DATETIME NOT NULL
);
