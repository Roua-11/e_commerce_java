CREATE DATABASE ecommerce_bd;
USE ecommerce_bd;

-- TABLE USERS
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100)
);

-- TABLE PRODUCTS
CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    price DOUBLE,
    stock INT,
    category VARCHAR(50)
);

-- TABLE ORDERS
CREATE TABLE orders (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    total DOUBLE,
    status VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- TABLE PAYMENTS
CREATE TABLE payments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    method VARCHAR(50),
    validated BOOLEAN,
    FOREIGN KEY (order_id) REFERENCES orders(id)
);

-- ADMIN PAR DEFAUT
INSERT INTO users (name, email, password)
VALUES ('Admin', 'admin@gmail.com', '1234');