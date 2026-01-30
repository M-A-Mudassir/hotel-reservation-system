# hotel-reservation-system
Java + JDBC based Hotel Reservation System
# 🏨 Hotel Reservation System (Java + JDBC)

A **console-based Hotel Reservation System** developed using **Java** and **MySQL**, implementing complete **CRUD operations** with secure database interaction using **JDBC and PreparedStatement**.

This project demonstrates strong fundamentals of **Java backend development**, database connectivity, and secure coding practices. It is suitable for **academic projects, internships, and entry-level backend roles**.

---

## 🚀 Features

- ✅ Reserve a room
- 📋 View all reservations
- 🔍 Get room number using reservation ID and guest name
- ✏️ Update reservation details
- ❌ Delete a reservation
- 🔐 Secure database connection (no hardcoded credentials)
- 🧾 Menu-driven console interface

---

## 🛠️ Tech Stack

- **Language:** Java  
- **Database:** MySQL  
- **Database Connectivity:** JDBC  
- **IDE:** IntelliJ IDEA / Eclipse  
- **Version Control:** Git & GitHub  

---

## 📂 Project Structure

hotel-reservation-system/

│

├── HotelReservationSystem.java

├── db.properties (ignored for security)

├── README.md

├── .gitignore

---

## 🔐 Security Best Practices Used

- Database credentials stored in **`db.properties`**
- Sensitive files excluded using **`.gitignore`**
- SQL Injection prevention using **PreparedStatement**
- No credentials committed to GitHub

---

## ⚙️ How to Run the Project

### 1️⃣ Prerequisites

- Java JDK  17 or higher
- MySQL Server
- Git installed

---

### 2️⃣ Database Setup

```sql
CREATE DATABASE hotel_db;
USE hotel_db;

CREATE TABLE reservation (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_name VARCHAR(100),
    room_number INT,
    contact_number VARCHAR(15),
    reservation_data TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
