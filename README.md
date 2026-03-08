# Sprint 3 Maven Project

A Maven-based Java application.

## Project Structure

```
sprint3-app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       └── App.java
│   │   └── resources/
│   └── test/
│       ├── java/
│       │   └── com/example/
│       │       └── AppTest.java
│       └── resources/
└── pom.xml
```

## Build

To compile the project:
```bash
mvn clean compile
```

## Test

To run tests:
```bash
mvn test
```

## Package

To create a JAR file:
```bash
mvn clean package
```

## Run

To run the application:
```bash
mvn clean compile exec:java -Dexec.mainClass="com.example.App"
```

Or execute the JAR:
```bash
java -jar target/sprint3-app-1.0.0.jar
```

## Requirements

- Java 11 or higher
- Maven 3.6.0 or higher
