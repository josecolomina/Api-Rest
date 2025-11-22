# Spring Boot Microservices Portfolio

This project demonstrates a robust and secure microservices architecture using **Java**, **Spring Boot**, and **Spring Cloud**. It is designed to serve as the backend for a personal portfolio, managing users and projects.

## 🚀 Tech Stack

*   **Java 17**
*   **Spring Boot 3.x**
*   **Spring Cloud** (Eureka, Gateway)
*   **Spring Security** & **JWT** (JSON Web Tokens)
*   **OpenAPI / Swagger** (Automated Documentation)
*   **Maven** (Dependency Management)

## 🏗️ System Architecture

The system consists of the following microservices:

1.  **Discovery Service (Eureka Server)**: Port `8761`. Acts as a service registry, allowing microservices to discover each other dynamically.
2.  **API Gateway**: Port `8080`. The single entry point for all external requests. Routes traffic to the appropriate service.
3.  **Auth Service**: Port `9898`. Handles user registration and authentication. Issues JWT tokens for accessing protected resources.
4.  **Project Service**: Port `8081`. The "Core" service that manages portfolio project information. Exposes a REST API documented with Swagger.

## ⚙️ Setup and Execution

### Prerequisites
*   JDK 17 or higher installed.
*   Maven installed.

### Steps to Run

1.  **Clone the repository**:
    ```bash
    git clone <repo-url>
    cd microservices-portfolio
    ```

2.  **Build the project**:
    ```bash
    mvn clean install
    ```

3.  **Start the services (in this order)**:
    *   **Discovery Service**:
        ```bash
        cd discovery-service
        mvn spring-boot:run
        ```
    *   **API Gateway**:
        ```bash
        cd api-gateway
        mvn spring-boot:run
        ```
    *   **Auth Service**:
        ```bash
        cd auth-service
        mvn spring-boot:run
        ```
    *   **Project Service**:
        ```bash
        cd project-service
        mvn spring-boot:run
        ```

## 🔒 Security (JWT)

The system uses JWT to secure endpoints.
1.  Register a user at `POST /auth/register`.
2.  Login at `POST /auth/token` to get a token.
3.  Use the token in the `Authorization: Bearer <token>` header for requests to `Project Service`.

## 📖 API Documentation

Once services are running, you can access the interactive documentation (Swagger UI) for the Project Service:

*   **Direct URL**: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)
