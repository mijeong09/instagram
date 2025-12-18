# Project Overview

This is an Instagram clone project built with Spring Boot, Java, and Thymeleaf. It allows users to sign up, log in, create posts with images, view a feed of posts from users they follow, like and comment on posts, and search for posts.

## Technologies Used

*   **Backend:** Java 21, Spring Boot 3.5.8
*   **Database:** MySQL, Spring Data JPA
*   **Authentication:** Spring Security
*   **Frontend:** Thymeleaf, JavaScript
*   **Build Tool:** Gradle

## Architecture

The project follows a standard Model-View-Controller (MVC) architecture:

*   **Controllers:** Handle HTTP requests and map them to appropriate services.
*   **Services:** Contain the business logic of the application.
*   **Repositories:** Interact with the database using Spring Data JPA.
*   **Entities:** Represent the database tables as Java objects.
*   **DTOs:** (Data Transfer Objects) are used to transfer data between the client and the server.
*   **Templates:** (Thymeleaf) are used to render the user interface.

# Building and Running

## Prerequisites

*   Java 21
*   MySQL server

## Configuration

1.  **Database:** Configure the MySQL connection in `src/main/resources/application.properties`. The default settings are:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/instagram?useSSL=false&serverTimezone=Asia/Seoul&characterEncoding=UTF-8&allowPublicKeyRetrieval=true
    spring.datasource.username=root
    spring.datasource.password=password
    ```

2.  **File Uploads:** The directory for file uploads is configured in `src/main/resources/application.properties`. The default is:
    ```properties
    file.upload-dir=uploads
    ```
    Make sure this directory exists or is created by the application.

## Running the Application

You can run the application using the Gradle wrapper:

```bash
./gradlew bootRun
```

The application will be available at `http://localhost:8080`.

# Development Conventions

*   **Code Style:** The code generally follows standard Java conventions.
*   **Testing:** The project includes a basic test setup with JUnit 5 and Spring Boot Test, but there are no significant tests implemented yet.
*   **Dependencies:** Dependencies are managed with Gradle.
*   **Database Schema:** The database schema is automatically updated by Hibernate based on the entity classes (`spring.jpa.hibernate.ddl-auto=update`).
