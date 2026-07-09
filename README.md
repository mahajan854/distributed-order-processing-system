# Distributed Order Processing System

A full stack distributed order processing application built using Spring Boot and React JS.

The system handles product inventory, order processing, payment workflow, asynchronous communication using Kafka, scheduled jobs and dashboard monitoring.


## Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Apache Kafka
- Maven
- Swagger

### Frontend
- React JS
- Axios
- Bootstrap
- Vite


## Architecture


React Frontend
        |
        |
        v

Spring Boot REST APIs

        |
        |
        v

Service Layer
(Business Logic)

        |
        |
        v

Repository Layer

        |
        |
        v

MySQL Database



Kafka Flow:


Order Created

        |
        v

Kafka Producer

        |
        v

Payment Topic

        |
        v

Kafka Consumer

        |
        v

Payment Processing



## Features


### Product Management

- Create products
- View product inventory
- Manage available stock


### Order Processing

- Create customer orders
- Validate product availability
- Reduce inventory after order creation
- Maintain order status


### Payment Processing

- Process payment request
- Handle payment success and failure
- Restore inventory on payment failure


### Kafka Integration

Kafka is used for asynchronous payment processing.

Producer publishes payment events after order creation.

Consumer listens to events and processes payments asynchronously.


### Scheduler

Background scheduler checks pending orders.

If payment is not completed within configured time:

- Order is cancelled
- Inventory is restored


### Dashboard

Provides order analytics:

- Total Orders
- Pending Orders
- Failed Orders
- Revenue


## API Documentation

Swagger URL:

http://localhost:8080/swagger-ui/index.html


## Run Backend


cd backend/order-service

mvn spring-boot:run



## Run Frontend


cd frontend

npm install

npm run dev



Frontend URL:

http://localhost:5173


## Database

MySQL database is used.

Hibernate automatically creates tables using Spring Data JPA configuration.


## Author

Developed as a Full Stack Distributed Order Processing System.