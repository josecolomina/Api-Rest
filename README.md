# Portfolio de Microservicios con Spring Boot

Este proyecto demuestra una arquitectura de microservicios robusta y segura utilizando **Java**, **Spring Boot** y **Spring Cloud**. Está diseñado para servir como backend de un portafolio personal, gestionando usuarios y proyectos.

## 🚀 Tecnologías Utilizadas

*   **Java 17**
*   **Spring Boot 3.x**
*   **Spring Cloud** (Eureka, Gateway)
*   **Spring Security** & **JWT** (JSON Web Tokens)
*   **OpenAPI / Swagger** (Documentación automática)
*   **Maven** (Gestión de dependencias)

## 🏗️ Arquitectura del Sistema

El sistema se compone de los siguientes microservicios:

1.  **Discovery Service (Eureka Server)**: Puerto `8761`. Actúa como registro de servicios, permitiendo que los microservicios se encuentren entre sí dinámicamente.
2.  **API Gateway**: Puerto `8080`. Es el punto de entrada único para todas las peticiones externas. Enruta el tráfico al servicio correspondiente.
3.  **Auth Service**: Puerto `9898`. Gestiona el registro de usuarios y la autenticación. Genera tokens JWT válidos para acceder a los recursos protegidos.
4.  **Project Service**: Puerto `8081`. Servicio "Core" que gestiona la información de los proyectos del portafolio. Expone una API REST documentada con Swagger.

## ⚙️ Configuración y Ejecución

### Prerrequisitos
*   JDK 17 o superior instalado.
*   Maven instalado.

### Pasos para ejecutar

1.  **Clonar el repositorio**:
    ```bash
    git clone <url-del-repo>
    cd microservices-portfolio
    ```

2.  **Compilar el proyecto**:
    ```bash
    mvn clean install
    ```

3.  **Iniciar los servicios (en este orden)**:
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

## 🔒 Seguridad (JWT)

El sistema utiliza JWT para asegurar los endpoints.
1.  Registra un usuario en `POST /auth/register`.
2.  Haz login en `POST /auth/token` para obtener un token.
3.  Usa el token en la cabecera `Authorization: Bearer <token>` para las peticiones a `Project Service`.

## 📖 Documentación de la API

Una vez iniciados los servicios, puedes acceder a la documentación interactiva (Swagger UI) del servicio de proyectos:

*   **URL Directa**: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)
