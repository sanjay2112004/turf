-- Create the database (matches DBConnection URL)
CREATE DATABASE IF NOT EXISTS turfBookingsystem;
USE turfBookingsystem;

-- Create Users table
CREATE TABLE IF NOT EXISTS Users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) UNIQUE NOT NULL,
  password VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL
);

-- Create Bookings table (no extra columns)
CREATE TABLE IF NOT EXISTS Bookings (
  booking_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  location VARCHAR(100) NOT NULL,
  turf_name VARCHAR(100) NOT NULL,
  time_slot VARCHAR(50) NOT NULL,
  CONSTRAINT fk_bookings_user FOREIGN KEY (user_id) REFERENCES Users(user_id)
);

-- Optional seed data
INSERT INTO Users (username, password, email) VALUES
('sanjay', 'pass123', 'sanjay@example.com')
ON DUPLICATE KEY UPDATE username=VALUES(username);

