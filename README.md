# Employee Payroll Management System

A desktop-based Employee Payroll Management System developed using **Java Swing, JDBC, MySQL, and FlatLaf**. The system provides a simple interface for managing employees, departments, attendance, leaves, salaries, payroll, and payslips.

---

## 📌 Project Overview

The Employee Payroll Management System is designed to manage employee information and automate the monthly payroll process.

The application allows administrators to manage employees, departments, attendance, leave records, salary details, and generate monthly payroll. It also provides payroll history, payment status tracking, and payslip generation.

The project follows a simple layered architecture:

```text
Swing UI
   ↓
Service Layer
   ↓
DAO Layer
   ↓
JDBC
   ↓
MySQL
🚀 Features

🔐 Authentication
Admin login
Employee login
Username and password validation
Role-based access
Logout functionality

👨‍💼 Employee Management
Add employee
Update employee
Delete employee
Activate/deactivate employee
Search employees
View employee details


🏢 Department Management
Add department
Update department
Delete department
Assign employees to departments
View employees by department


📅 Attendance Management
Mark employee attendance
Present/Absent status
Attendance history
Calculate monthly working days
Calculate monthly present days
View attendance records

📝 Leave Management
Apply for leave
Approve leave
Reject leave
View leave history
Manage leave types
Track leave balance


💰 Salary Management
Basic salary
HRA
Allowances
Bonus
PF
Tax
Other deductions
Automatic gross salary calculation
Automatic deduction calculation
Automatic net salary calculation


🧾 Payroll Management
Generate monthly payroll
Calculate gross salary
Calculate total deductions
Calculate net salary
Prevent duplicate payroll generation
View payroll history
Search payroll
Filter payroll by employee
Filter payroll by month
Filter payroll by payment status
Mark payroll as Pending/Paid


📄 Payslip
View employee payslip
Display employee details
Display salary details
Display earnings
Display deductions
Display gross salary
Display net salary
Print payslip
Save payslip


📊 Dashboard
Total employees
Present employees
Absent employees
Pending leaves
Current payroll information
Recent activity
Quick access to application modules


📈 Reports
Employee reports
Attendance reports
Leave reports
Salary reports
Payroll reports
Monthly payroll information


🔎 Search and Filter
Search employees
Search payroll records
Filter payroll by employee
Filter payroll by month
Filter payroll by payment status


🛠️ Technologies Used
Technology	Purpose
Java 22	Application development
Java Swing	Desktop GUI
FlatLaf	Modern Swing interface
JDBC	Database connectivity
MySQL	Database management
IntelliJ IDEA	Development environment
                    ┌──────────────────┐
                    │     Swing UI     │
                    │    Ui Package    │
                    └────────┬─────────┘
                             │
                             ▼
                    ┌──────────────────┐
                    │  Service Layer   │
                    │  Business Logic  │
                    └────────┬─────────┘
                             │
                             ▼
                    ┌──────────────────┐
                    │    DAO Layer     │
                    │ Database Access  │
                    └────────┬─────────┘
                             │
                             ▼
                    ┌──────────────────┐
                    │      JDBC        │
                    └────────┬─────────┘
                             │
                             ▼
                    ┌──────────────────┐
                    │      MySQL       │
                    └──────────────────┘
Layer Responsibilities
UI Layer

Responsible for:

User interface
User input
Buttons and events
Displaying information
Input validation
Navigation between screens
Service Layer

Responsible for:

Business logic
Validation
Payroll calculations
Processing application operations
Communication between UI and DAO
DAO Layer

Responsible for:

SQL queries
INSERT operations
SELECT operations
UPDATE operations
DELETE operations
Database operations
JDBC

JDBC provides communication between the Java application and MySQL database.

MySQL

MySQL stores employee, department, attendance, leave, salary, and payroll information.

📂 Project Structure
Employee-Payroll-Management-System
│
├── src
│   │
│   ├── dao
│   │   ├── AttendanceDAO.java
│   │   ├── EmployeeDAO.java
│   │   ├── PayrollDAO.java
│   │   ├── SalaryDAO.java
│   │   └── UserDAO.java
│   │
│   ├── model
│   │   ├── Attendance.java
│   │   ├── Employee.java
│   │   ├── Payroll.java
│   │   ├── Salary.java
│   │   └── User.java
│   │
│   ├── service
│   │   ├── AttendanceService.java
│   │   ├── AuthService.java
│   │   ├── EmployeeService.java
│   │   ├── PayrollService.java
│   │   └── SalaryService.java
│   │
│   ├── Ui
│   │   ├── LoginFrame.java
│   │   ├── DashboardFrame.java
│   │   ├── EmployeeFrame.java
│   │   ├── AttendanceFrame.java
│   │   ├── LeaveFrame.java
│   │   ├── SalaryFrame.java
│   │   ├── PayrollFrame.java
│   │   └── PayslipFrame.java
│   │
│   └── util
│       └── DBConnection.java
│
├── README.md
└── database.sql



🗄️ Database

The application uses MySQL as the relational database.

Database Name
payroll_db
Main Tables
users
departments
employees
attendance
leaves
leave_types
salary
payroll



Database Relationships
departments
      │
      │ 1
      │
      │ N
   employees
      │
      ├──────── attendance
      │
      ├──────── leaves
      │
      ├──────── salary
      │
      └──────── payroll

users ───────── employees
Relationships Explained
One department can have many employees.
One employee can have many attendance records.
One employee can have many leave records.
One employee can have salary records.
One employee can have multiple payroll records.
A user account can be linked to an employee.



💵 Payroll Calculation

The system automatically calculates the monthly salary.

Gross Salary
Gross Salary =
Basic Salary
+ HRA
+ Allowances
+ Bonus
Total Deduction
Total Deduction =
PF
+ Tax
+ Other Deductions
Net Salary
Net Salary =
Gross Salary - Total Deduction
Example
Basic Salary    = ₹30,000
HRA             = ₹6,000
Allowances      = ₹3,000
Bonus           = ₹2,000

Gross Salary    = ₹41,000

PF              = ₹3,000
Tax             = ₹1,500
Other Deduction = ₹500

Total Deduction = ₹5,000

Net Salary      = ₹36,000




📅 Attendance and Payroll

Attendance records can be used while generating monthly payroll.

Example:

Employee       : Rahul Patil
Month          : September 2026

Working Days   : 26
Present Days   : 24

The payroll record stores attendance and salary information for the selected month.




🔌 JDBC

The application uses JDBC to communicate with MySQL.

Java Application
       ↓
JDBC Driver
       ↓
MySQL Server
       ↓
payroll_db

The database connection is handled through:

src/util/DBConnection.java

SQL operations use PreparedStatement.

Example:

String sql =
        "SELECT * FROM employees WHERE employee_id = ?";

PreparedStatement statement =
        connection.prepareStatement(sql);

statement.setInt(1, employeeId);

PreparedStatement is used to safely pass parameters to SQL queries and helps protect against SQL injection.



⚙️ Installation and Setup
1. Requirements

Install the following:

JDK 22
IntelliJ IDEA
MySQL Server
MySQL Workbench
MySQL Connector/J
FlatLaf
2. Clone the Repository
git clone <your-repository-url>

Open the project in IntelliJ IDEA.

3. Create Database

Open MySQL Workbench and execute:

CREATE DATABASE payroll_db;

Then:

USE payroll_db;
4. Create Tables

Create the required tables:

users
departments
employees
attendance
leaves
leave_types
salary
payroll

Make sure the primary keys and foreign key relationships are properly configured.

5. Configure Database Connection

Open:

src/util/DBConnection.java

Update the MySQL credentials:

private static final String URL =
        "jdbc:mysql://localhost:3306/payroll_db";

private static final String USER =
        "root";

private static final String PASSWORD =
        "your_password";

Replace:

your_password

with your local MySQL password.

Do not upload your real database password to GitHub.

6. Add Dependencies

Make sure the project contains:

MySQL Connector/J
FlatLaf

Add them through IntelliJ IDEA or your project dependency configuration.

7. Run the Application

Run:

LoginFrame.java

The application will open with the login screen.



🔑 Demo Login
Admin
Username: admin
Password: admin123
Role: ADMIN
Employee
Username: amit
Password: amit123
Role: EMPLOYEE

These credentials are intended for development/testing purposes.


🧪 Testing

The major functionalities tested include:

MySQL database connection
User authentication
Employee CRUD operations
Department management
Attendance management
Leave management
Salary management
Payroll generation
Duplicate payroll prevention
Payroll search
Payroll filtering
Payment status update
Payslip generation



🔒 Security

The project uses:

PreparedStatement
Input validation
Role-based access
Primary keys
Foreign keys
Relational database design

The current password storage is intended for a learning/demo project.

For production use, password hashing and secure credential management should be implemented.




📚 Key Concepts Demonstrated

This project demonstrates practical knowledge of:

Core Java
Object-Oriented Programming
Encapsulation
Exception Handling
Collections
Java Swing
Event Handling
JDBC
PreparedStatement
MySQL
SQL
CRUD Operations
SQL Joins
Primary Keys
Foreign Keys
DAO Pattern
Service Layer
Layered Architecture
Input Validation
Database Relationships


🎯 Interview Project Explanation
Short Explanation

I developed an Employee Payroll Management System using Java Swing, JDBC, and MySQL. The system manages employees, departments, attendance, leaves, salary details, and monthly payroll. Payroll is generated using salary and attendance information. I used a layered architecture with UI, Service, and DAO layers, and JDBC with PreparedStatement for database operations. The application also provides payroll history, payment status tracking, and payslip generation.


💡 Key Technical Highlights
1. Layered Architecture
UI
 ↓
Service
 ↓
DAO
 ↓
JDBC
 ↓
MySQL

This separates the user interface, business logic, and database operations.

2. PreparedStatement

Parameterized SQL queries are used for database operations.

3. Foreign Keys

Foreign keys maintain relationships between:

Department → Employee
Employee → Attendance
Employee → Leave
Employee → Salary
Employee → Payroll
4. Automatic Payroll Calculation
Basic Salary
     +
HRA
     +
Allowances
     +
Bonus
     ↓
Gross Salary
     ↓
Deductions
     ↓
Net Salary
5. Payroll History

Payroll records are stored in MySQL and can be searched or filtered using:

Employee
Month
Payment Status


🔮 Future Enhancements

Possible future improvements include:

Password hashing
PDF payslip generation
Email payslip delivery
Advanced reports
Attendance calendar
Automated salary processing
Database backup and restore
More detailed role permissions
