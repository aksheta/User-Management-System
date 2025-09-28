User Management System (JSP / Servlet / JDBC)

A simple user management web application built with JSP, Servlets, and MySQL (JDBC).
Currently, it supports:

➕ Add new users

📋 View a list of users

📂 Project Structure
User-Management-System/
│
├── src/main/java         → Java source code (servlets, models, config, entities)  
│   ├── org.ad.config      → Database configuration  
│   ├── org.ad.controller  → Servlets (Site.java, etc.)  
│   ├── org.ad.model       → Model classes (UsersModel)  
│   └── org.ad.entity      → Entity classes (User)  
│
├── src/main/webapp        → Web content  
│   ├── WEB-INF            → web.xml, JSP folder  
│   ├── adduser.jsp        → Form to add a user  
│   ├── listusers.jsp      → Display list of users  
│   └── include, assets, etc.
│
├── pom.xml                → Maven project descriptor  
├── .gitignore             → Files/folders to ignore  
└── README.md

🛠️ Prerequisites

Java Development Kit (JDK)

Apache Tomcat (or any servlet container)

MySQL database

Maven

🔧 Setup & Run

Clone the repository

git clone https://github.com/aksheta/User-Management-System.git
cd User-Management-System


Configure database

Create a database (e.g. ad) in MySQL.

Create table users with columns:

CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(45),
  email VARCHAR(45)
);


Update your DatabaseConfig.java with the correct JDBC URL, username, and password.

Build the project

mvn clean package


This produces a WAR file under target/.

Deploy to Tomcat

Copy the WAR to Tomcat’s webapps folder (or deploy via your IDE).

Start Tomcat.

Access the application

Navigate in browser:

http://localhost:8080/<your-app-context>/site?page=listusers


To add a user: ?page=adduser

To list users: ?page=listusers
