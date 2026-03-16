# Simple Student Management System

A beginner-friendly console application built using **Java** and **JDBC**. It acts as a basic Student Management System allowing users to perform CRUD (Create, Read, Update, Delete) operations on a MySQL database. 

## Features
- **Add** new students (Name, Email, Course).
- **View** all registered students.
- **Update** student details.
- **Delete** a student record.
- **Environment Configuration**: Database credentials are kept secure using `dotenv-java`.

## Prerequisites
To run this project, make sure you have the following installed on your machine:
- **Java Development Kit (JDK)** 11 or higher
- **MySQL Server**
- **Maven** (optional, but highly recommended)

## Setup Instructions

### 1. Database Setup
Ensure your MySQL server is running. Create the database and necessary table by running the following SQL script in your MySQL client (like MySQL Workbench, phpMyAdmin, or terminal):

```sql
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    course VARCHAR(100)
);
```

### 2. Configure Environment Variables
In the root directory of the project, create a file named `.env`. DO NOT commit this file to GitHub!
Add your MySQL database URL, username, and password to this file:

```env
DB_URL=jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
DB_USER=root
DB_PASSWORD=your_mysql_password
```

## How to Run

### Option A: Using Maven (Recommended)
If you have Maven installed on your system, you can build and run the project automatically from your terminal:

```sh
# Step 1: Compile the project and download all dependencies defined in pom.xml
mvn clean compile

# Step 2: Run the application
mvn exec:java -Dexec.mainClass="com.sms.Main"
```

### Option B: Using an IDE (VS Code, IntelliJ, Eclipse)
1. Open the project folder in your IDE.
2. Allow your IDE to automatically sync the Maven project (this will download `mysql-connector-java` and `dotenv-java`).
3. Open `src/main/java/com/sms/Main.java`.
4. Click the **Run** button provided by your IDE.

### Option C: Using Manual Terminal Commands (Windows PowerShell)
If you prefer running this directly from your PowerShell terminal without Maven, you can use the following script to download the dependencies, compile the project, and run it:

```powershell
# 1. Download the java-dotenv library
$dotenvUrl = "https://repo1.maven.org/maven2/io/github/cdimascio/dotenv-java/2.3.2/dotenv-java-2.3.2.jar"
$dotenvOutput = "lib\dotenv-java-2.3.2.jar"
if (-not (Test-Path $dotenvOutput)) { Invoke-WebRequest -Uri $dotenvUrl -OutFile $dotenvOutput }

# 2. Compile all the Java files with BOTH libraries
javac -cp "lib/dotenv-java-2.3.2.jar" -d target/classes src/main/java/com/sms/model/*.java src/main/java/com/sms/util/*.java src/main/java/com/sms/dao/*.java src/main/java/com/sms/*.java   

# 3. Start the Application!
java -cp "target/classes;lib/mysql-connector-java-8.0.28.jar;lib/dotenv-java-2.3.2.jar" com.sms.Main
```
