# Ecommerce Backend Application

## Project Overview

This project is a complete Ecommerce Backend Application developed using Java, Spring Boot, Spring Data JPA, and MySQL. The application simulates real-world ecommerce backend operations by providing RESTful APIs for cart management, checkout processing, coupon handling, inventory management, and order tracking.

The system allows users to add products to a shopping cart, update product quantities, remove items from the cart, and view cart details. During checkout, the application validates product stock availability, applies coupon discounts, simulates payment processing, creates orders with order items, updates inventory stock, and clears the cart after successful checkout.

The application follows a layered architecture with Controllers, Services, Repositories, DTOs, Entities, and Exception Handling for clean code organization and maintainability.

Key backend engineering concepts implemented in this project include:

- REST API development using Spring Boot
- Database integration using Spring Data JPA and Hibernate
- Entity relationship mapping (One-to-One, One-to-Many, Many-to-One)
- Transaction management for checkout workflow
- Coupon discount application logic
- Inventory stock validation and updates
- Order management with pagination support
- Exception handling for business validation scenarios
- API documentation using Postman
- Unit testing using JUnit

This project demonstrates practical backend development skills aligned with real ecommerce application workflows and serves as a portfolio-ready Spring Boot backend project.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## Features
- Add to cart
- Update cart
- Remove cart
- Checkout
- Coupon support
- Payment simulation
- Inventory management
- Order history
- Pagination

## API Endpoints
- POST   http://localhost:8080/api/cart/add
- PUT    http://localhost:8080/api/cart/update
- DELETE http://localhost:8080/api/cart/remove
- GET    http://localhost:8080/api/cart/{userId}
- POST   http://localhost:8080/api/checkout
- GET    http://localhost:8080/api/orders/{userId}

## Run Project
1. Create MySQL DB
2. Update application.properties
3. Run application
4. Open Postman
