CREATE DATABASE ecommerce_db;
USE ecommerce_db;
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    email VARCHAR(100)
);
INSERT INTO users(name, email)
VALUES
('Praveen', 'praveen@gmail.com'),
('Sweety', 'sw@gmail.com'),
('Rahul', 'rahul@gmail.com'),
('Anitha', 'anitha@gmail.com'),
('Ravi', 'ravi@gmail.com'),
('Kiran', 'kiran@gmail.com');
SELECT * FROM users;

CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    price DECIMAL(10,2),
    stock_quantity INT
);

INSERT INTO products(name, price, stock_quantity)
VALUES
('Laptop', 50000, 40),
('Phone', 25000, 55),
('Headphones', 3000, 50),
('Keyboard', 1500, 60);
SELECT * FROM products;

CREATE TABLE coupons (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(20),
    discount_type VARCHAR(20),
    discount_value DECIMAL(10,2),
    expiry_date DATE
);
INSERT INTO coupons
(code, discount_type, discount_value, expiry_date)
VALUES
('SAVE10', 'PERCENTAGE', 10, '2026-12-31');


SELECT
    o.id AS order_id,
    u.name AS customer_name,
    u.email,
    p.name AS product_name,
    oi.quantity,
    oi.price,
    o.total_amount,
    o.status,
    o.created_at,
    p.stock_quantity
FROM orders o
JOIN users u ON o.user_id = u.id
JOIN order_items oi ON oi.order_id = o.id
JOIN products p ON oi.product_id = p.id;

SELECT * FROM orders;
SELECT * FROM order_items;
SELECT * FROM products;
SELECT * FROM coupons;
SELECT * FROM carts;
SELECT * FROM cart_items;
