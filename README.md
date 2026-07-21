Customer Portal Management System
A simple and secure Customer Portal Management System built using Spring Boot, Spring Security, Spring Data JPA, Thymeleaf, and MySQL. The application allows users to register, log in securely, and perform CRUD (Create, Read, Update, Delete) operations on customer records.

Features
User Module
User Registration (Signup)
Secure Login
Logout
Password Encryption using BCryptPasswordEncoder
Authentication using Spring Security
Custom UserDetailsService Implementation
Customer Module
Add Customer
View All Customers
Update Customer Details
Delete Customer
Dashboard Page
Technologies Used
Java 21
Spring Boot 3.x
Spring MVC
Spring Security
Spring Data JPA
Hibernate
Thymeleaf
MySQL
Maven
Bootstrap 5
HTML5
CSS3
Project Structure
Customer Portal
│
├── controller
│     ├── AuthController
│     └── CustomerController
│
├── service
│     ├── UserService
│     ├── CustomerService
│
├── repository
│     ├── UserRepository
│     └── CustomerRepository
│
├── model
│     ├── User
│     └── Customer
│
├── security
│     ├── SecurityConfig
│     ├── CustomUserDetails
│     └── CustomUserDetailsService
│
├── templates
│     ├── login.html
│     ├── signup.html
│     ├── dashboard.html
│     ├── list-customers.html
│     ├── add-customer.html
│     └── update-customer.html
│
└── application.properties
Spring Security
The application is protected using Spring Security.

Public URLs
/
/login
/signup
/register
/css/**
/js/**
/images/**
These URLs are accessible without authentication.

All other URLs require successful login.

Password Encryption
Passwords are never stored as plain text.

This project uses:

BCryptPasswordEncoder
During registration:

User Password
        │
        ▼
BCryptPasswordEncoder
        │
        ▼
Encrypted Password
        │
        ▼
Stored in MySQL Database
During Login:

Entered Password
        │
        ▼
BCryptPasswordEncoder.matches()
        │
        ▼
Encrypted Password from Database
Spring Security automatically verifies the password using BCrypt.

Authentication Flow
User

   │

Signup

   │

Password Encrypted

   │

Stored in Database

   │

Login

   │

Spring Security

   │

CustomUserDetailsService

   │

UserRepository

   │

Authentication Successful

   │

Dashboard
CRUD Operations
Create Customer
/customers/add
Save Customer
POST /customers/save
View Customers
GET /customers
Edit Customer
GET /customers/edit/{id}
Update Customer
POST /customers/update
Delete Customer
GET /customers/delete/{id}
User Registration
A new user can register from

/signup
The password entered by the user is encrypted before saving into the database.

Login
Registered users can log in from

/login
After successful authentication, users are redirected to

/dashboard
Database Tables
User
Column	Description
id	Primary Key
username	Login Username
email	User Email
password	BCrypt Encrypted Password
role	USER
Customer
Column	Description
id	Primary Key
firstName	Customer First Name
lastName	Customer Last Name
email	Email Address
phone	Mobile Number
Security Components
SecurityFilterChain
DaoAuthenticationProvider
BCryptPasswordEncoder
UserDetailsService
CustomUserDetailsService
Spring Security Authentication
Application Workflow
User
   │
   ▼
Signup
   │
   ▼
Password Encryption (BCrypt)
   │
   ▼
Database
   │
   ▼
Login
   │
   ▼
Authentication
   │
   ▼
Dashboard
   │
   ▼
Customer CRUD Operations
Future Enhancements
Role-Based Authorization (ADMIN / USER)
Email Verification
Forgot Password
Password Reset
Customer Search
Pagination & Sorting
Profile Management
REST API Integration
JWT Authentication
Docker Deployment
Unit Testing using JUnit
Global Exception Handling
Swagger/OpenAPI Documentation
How to Run
Clone the repository.
git clone https://github.com/your-repository/customer-portal.git
Configure MySQL in application.properties.

Create the database.

customer_portal
Run the Spring Boot application.

Open your browser.

http://localhost:8080
Register a new user.

Login.

Perform Customer CRUD operations.

Learning Objectives
This project demonstrates:

Spring Boot MVC Architecture
Spring Security Authentication
BCrypt Password Encryption
User Registration & Login
Thymeleaf Integration
CRUD Operations
Spring Data JPA & Hibernate
MVC Design Pattern
Layered Architecture
MySQL Database Integration
Author
Srikanth
Java Full Stack Trainer
VCube Software Solutions

Happy Coding!
