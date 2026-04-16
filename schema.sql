CREATE DATABASE IF NOT EXISTS chat_app;
USE chat_app;

CREATE TABLE IF NOT EXISTS friends (
    name VARCHAR(255) PRIMARY KEY,
    contact VARCHAR(255),
    email VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS inbox (
    id INT AUTO_INCREMENT PRIMARY KEY,
    friend_name VARCHAR(255),
    message TEXT,
    date DATETIME,
    FOREIGN KEY (friend_name) REFERENCES friends(name)
);

CREATE TABLE IF NOT EXISTS store (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS mobile (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    price DOUBLE,
    store_id INT,
    FOREIGN KEY (store_id) REFERENCES store(id)
);
