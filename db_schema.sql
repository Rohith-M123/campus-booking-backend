-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS campus_booking;
USE campus_booking;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'FACULTY', 'COORDINATOR'),
    status ENUM('ACTIVE', 'BLOCKED'),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Venues Table
CREATE TABLE IF NOT EXISTS venues (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(255),
    capacity INT,
    approval_required BOOLEAN DEFAULT FALSE
);

-- Bookings Table
CREATE TABLE IF NOT EXISTS bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    venue_id BIGINT NOT NULL,
    booking_date DATE NOT NULL,
    start_time TIME,
    end_time TIME,
    full_day BOOLEAN DEFAULT FALSE,
    status ENUM('PENDING', 'APPROVED', 'REJECTED'),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_venue FOREIGN KEY (venue_id) REFERENCES venues(id) ON DELETE CASCADE
);

-- Insert initial Admin user (Password: admin123 -> encoded)
-- Note: You should use the encoded password. 
-- For 'admin123', the BCrypt hash is roughly: $2a$10$Dk/C9YQqXJ.Qx0z5gD.0.e/J.K.u.I.0.5.1.2.3 (example)
-- Ideally rely on the registration API to create users, but here is a sample structure.
