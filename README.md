# UIU Lost and Found Portal

A simple Spring Boot web application for managing lost and found items on campus.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Thymeleaf
- MySQL
- Maven

## Prerequisites

Before running the project, make sure the following software is installed:

- Java JDK 17 or later
- Maven
- MySQL Server
- VS Code / IntelliJ IDEA

## Database Setup

1. Create a MySQL database.

```sql
CREATE DATABASE lost_and_found;
```

2. Open the `application.properties` file.

3. Update the database username and password:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/lost_and_found
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

## How to Run the Project

### Step 1: Clone the Repository

```bash
git clone <repository-link>
```

### Step 2: Open the Project

Open the project in VS Code or IntelliJ IDEA.

### Step 3: Install Dependencies

```bash
mvn clean install
```

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Alternatively, run the main Spring Boot application class from your IDE.

### Step 5: Open in Browser

Visit:

```text
http://localhost:8080
```

## Project Structure

```text
src/
 ├── main/
 │   ├── java/
 │   ├── resources/
 │   └── templates/
 └── test/

pom.xml
```

## Features

- Report Lost Items
- Report Found Items
- View Item Listings
- Search Items
- Simple and User-Friendly Interface

## Author

Ahmad Nazmus Sakib

UIU - Advanced Object-Oriented Programming (AOOP) Project
