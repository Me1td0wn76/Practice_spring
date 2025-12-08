-- データベースの作成
CREATE DATABASE IF NOT EXISTS SpringDB;

-- データベースの選択
USE SpringDB;

-- usersテーブルの作成
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- サンプルユーザーの挿入（オプション）
INSERT INTO users (username, password) VALUES 
    ('testuser', 'password123'),
    ('admin', 'admin123');