-- Create database
CREATE DATABASE IF NOT EXISTS project_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE project_db;

-- User table
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'User ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT 'Username',
    password VARCHAR(100) NOT NULL COMMENT 'Password',
    real_name VARCHAR(50) COMMENT 'Real name',
    email VARCHAR(100) COMMENT 'Email',
    phone VARCHAR(20) COMMENT 'Phone number',
    avatar VARCHAR(255) COMMENT 'Avatar URL',
    status TINYINT DEFAULT 1 COMMENT 'Status: 0-Disabled, 1-Enabled',
    sex TINYINT DEFAULT 0 COMMENT 'Gender: 0-Female, 1-Male, 2-Other',
    dept_id VARCHAR(50) COMMENT 'Department ID',
    post_id VARCHAR(50) COMMENT 'Position ID',
    role_id VARCHAR(50) COMMENT 'Role ID',
    create_by BIGINT DEFAULT 0 COMMENT 'Creator ID',
    create_name VARCHAR(50) DEFAULT 'system' COMMENT 'Creator name',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_by BIGINT DEFAULT 0 COMMENT 'Updater ID',
    update_name VARCHAR(50) DEFAULT 'system' COMMENT 'Updater name',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    deleted TINYINT DEFAULT 0 COMMENT 'Logical delete: 0-Not deleted, 1-Deleted',
    INDEX idx_username (username),
    INDEX idx_status (status),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='System user table';

-- Insert sample data
INSERT INTO sys_user (username, password, real_name, email, phone, status, sex) VALUES
('admin', 'admin123', 'Administrator', 'admin@yourcompany.com', '13800138000', 1, 1),
('user001', 'user123', 'John Doe', 'john@yourcompany.com', '13800138001', 1, 1),
('user002', 'user123', 'Jane Smith', 'jane@yourcompany.com', '13800138002', 1, 0);

-- Create additional tables as needed
-- DROP TABLE IF EXISTS sys_role;
-- CREATE TABLE sys_role (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     role_name VARCHAR(50) NOT NULL,
--     role_code VARCHAR(50) NOT NULL,
--     status TINYINT DEFAULT 1,
--     create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
--     update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
--     deleted TINYINT DEFAULT 0,
--     UNIQUE KEY uk_role_code (role_code)
-- ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='System role table';
