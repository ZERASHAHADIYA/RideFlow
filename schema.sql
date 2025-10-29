-- RideFlow Database Schema
-- MySQL 8.0 Compatible

CREATE DATABASE IF NOT EXISTS cab_booking_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE cab_booking_db;

-- USER TABLE
CREATE TABLE user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    role ENUM('USER', 'DRIVER', 'ADMIN') NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_user_email (email),
    INDEX idx_user_role (role)
);

-- BOOKING TABLE
CREATE TABLE booking (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    driver_id BIGINT NULL,
    pickup_location VARCHAR(500) NOT NULL,
    drop_location VARCHAR(500) NOT NULL,
    fare DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    distance DECIMAL(8,2) NOT NULL,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completion_time TIMESTAMP NULL,
    status ENUM('PENDING', 'ACCEPTED', 'COMPLETED', 'CANCELLED') NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_booking_user FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    CONSTRAINT fk_booking_driver FOREIGN KEY (driver_id) REFERENCES user(id) ON DELETE SET NULL,
    CONSTRAINT chk_booking_fare CHECK (fare >= 0),
    CONSTRAINT chk_booking_distance CHECK (distance > 0),
    
    INDEX idx_booking_user_id (user_id),
    INDEX idx_booking_driver_id (driver_id),
    INDEX idx_booking_status (status)
);

-- FEEDBACK TABLE
CREATE TABLE feedback (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id BIGINT NOT NULL UNIQUE,
    rating INTEGER NOT NULL,
    comment TEXT NULL,
    feedback_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_feedback_booking FOREIGN KEY (booking_id) REFERENCES booking(id) ON DELETE CASCADE,
    CONSTRAINT chk_feedback_rating CHECK (rating BETWEEN 1 AND 5),
    
    INDEX idx_feedback_booking_id (booking_id),
    INDEX idx_feedback_rating (rating)
);

-- SAMPLE DATA
INSERT INTO user (name, email, password, phone, role) VALUES
('Admin User', 'admin@rideflow.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9tYoHPwk/y/zNW6', '9999999999', 'ADMIN'),
('John Driver', 'driver@rideflow.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9tYoHPwk/y/zNW6', '9876543210', 'DRIVER'),
('Jane Customer', 'user@rideflow.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9tYoHPwk/y/zNW6', '9123456789', 'USER');

INSERT INTO booking (user_id, driver_id, pickup_location, drop_location, fare, distance, status, completion_time) VALUES
(3, 2, 'Airport Terminal 1', 'City Center Mall', 275.00, 15.0, 'COMPLETED', '2024-01-15 14:30:00'),
(3, 2, 'Home Address', 'Office Complex', 125.00, 5.0, 'COMPLETED', '2024-01-16 09:15:00'),
(3, NULL, 'Railway Station', 'Hotel Grand', 200.00, 10.0, 'PENDING', NULL);

INSERT INTO feedback (booking_id, rating, comment) VALUES
(1, 5, 'Excellent service! Driver was very professional and punctual.'),
(2, 4, 'Good ride, clean car. Slightly delayed pickup.');