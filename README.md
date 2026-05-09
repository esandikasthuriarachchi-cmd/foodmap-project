# Online Food Ordering System

## Project Overview
This project is a backend implementation of an Online Food Ordering System developed using Spring Boot, Spring Data JPA, and MySQL.

The system allows users to register, log in, browse food items, manage carts, create orders, and process payments through REST APIs. A simple frontend interface was also created using HTML, CSS, and JavaScript to demonstrate backend functionality.

---

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- HTML
- CSS
- JavaScript
- Postman
- GitHub
- IntelliJ IDEA

---

## Features Implemented

### User Management
- User registration
- User login

### Food Item Management
- Add food item
- View all food items
- Update food items
- Delete food items

### Category Management
- Add category
- View categories

### Cart Management
- Create cart
- Add food items to cart
- View cart items

### Order Management
- Create order
- Add items to order
- View orders

### Payment Management
- Create payment
- Payment status tracking

### Additional Features
- Exception handling
- Logging
- RESTful API design
- Layered architecture

---

## Project Structure
The project follows layered architecture:

- Controller Layer
- Service Layer
- Repository Layer
- Entity Layer

---

## API Endpoints

### User APIs
- POST /users/register
- POST /users/login

### Category APIs
- GET /categories
- POST /categories

### Food Item APIs
- GET /fooditems
- POST /fooditems
- PUT /fooditems/{id}
- DELETE /fooditems/{id}

### Cart APIs
- POST /cart/create
- POST /cart/add
- GET /cart/{cartId}

### Order APIs
- POST /orders/create
- POST /orders/add
- GET /orders

### Payment APIs
- POST /payments/create

---

## Database Configuration
Database used: MySQL

Example configuration:

spring.datasource.url=jdbc:mysql://localhost:3306/foodapp
spring.datasource.username=root
spring.datasource.password=your_password

---

## How to Run the Project

1. Clone the repository
2. Open project in IntelliJ IDEA
3. Configure MySQL database
4. Update application.properties
5. Run FoodmapApplication.java
6. Test APIs using Postman
7. Open frontend in browser:
http://localhost:8081

---

## Limitations
The following advanced features were not fully implemented:
- JWT Authentication
- Spring Security authorization
- Role-based access control

---

## Author
Developed as coursework project submission.
