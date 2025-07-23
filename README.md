# Spring WatchLater

Spring WatchLater is a web application built with **Spring Boot** that allows users to save and manage a list of videos or content they want to watch later. This project demonstrates a typical full-stack application setup using **Spring Boot** for the backend and can be extended with a frontend framework like Angular.

## Features

- Add, update, and delete videos from the watch later list.
- View the list of saved videos.
- User authentication and authorization.
- RESTful APIs for integration with frontend applications.

## Technologies Used

- **Java 17** and **Spring Boot**
- **Maven** for dependency management
- **MongoDB** for data storage
- **Spring Security** for authentication and authorization
- **RESTful API** with **Spring Web**
- **Docker** for containerization

## Getting Started

### Prerequisites

- Java 17 or higher installed
- Maven installed
- MongoDB installed and running
- Docker (optional for containerization)

### Clone the Repository

```bash
git clone https://github.com/your-username/spring-watchlater.git
cd spring-watchlater
```

### Running Locally

1. Make sure **MongoDB** is installed and running.
2. Build the project using Maven:

```bash
mvn clean package
```

2. Run the application:

```bash
mvn spring-boot:run
```

### Running with Docker

1. Build the Docker image:

```bash
docker build -t spring-watchlater .
```

2. Run the Docker container:

```bash
docker run -p 8080:8080 spring-watchlater
```

## API Endpoints

### Authentication:
- **GET /auth/loginSuccess** - Authenticate using a valid Google token. Retrieves user details (name, email, picture, sub) and creates a user if not already present.

### WatchLater:

- **GET /watchlater** - Retrieve all saved videos for a user

- **POST /watchlater** - Add a new video to the watch later list

- **PUT /watchlater/{id}** - Update a saved video by ID

- **DELETE /watchlater/{id}** - Delete a saved video by ID

## Configuration

Edit the `application.properties` file to configure the database connection:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/biskop
```

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for more information.

## Contact

For any inquiries or contributions, please contact **HackintoshSA Team** at [hackintoshsa@gmail.com](mailto\:hackintoshsa@gmail.com).

