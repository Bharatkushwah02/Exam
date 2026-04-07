# Hospital Management System

A Java-based hospital management system with Swing GUI and MySQL database.

## Features
- Manage patients, doctors, wards, rooms, departments
- CRUD operations for patient records
- Search patients by ID
- GUI interface

## Setup
1. Install MySQL and create a database named 'hospital'.
2. Place your `mysql-connector-j-9.6.0.jar` file in the `lib` directory.
3. Update `DatabaseConnection.java` if your MySQL username or password is not the default `root` with empty password.

## Compile and Run
Compile (Windows):
```
javac -cp lib/mysql-connector-j-9.6.0.jar src/main/java/com/hospital/*.java
```

Run (Windows):
```
java -cp lib/mysql-connector-j-9.6.0.jar;src/main/java com.hospital.HospitalGUI
```

## Database
The application uses MySQL database 'hospital' with tables for patients, doctors, wards, rooms, departments. Tables are created automatically if they don't exist.