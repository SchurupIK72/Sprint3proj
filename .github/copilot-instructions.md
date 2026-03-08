# Copilot Instructions for Sprint 3 Maven Project

This document provides workspace-specific instructions for GitHub Copilot when working on this Maven Java project.

## Project Overview

- **Type**: Maven Java Project
- **Java Version**: 17+
- **Build Tool**: Maven 3.6.0+
- **Main Class**: `com.example.App`

## Development Guidelines

### Code Structure

- **Source Code**: `src/main/java/com/example/`
- **Test Code**: `src/test/java/com/example/`
- **Resources**: `src/main/resources/` and `src/test/resources/`
- **Build Output**: `target/`

### Common Commands

- Build: `mvn clean compile`
- Test: `mvn test`
- Package: `mvn clean package`
- Run: `mvn exec:java -Dexec.mainClass="com.example.App"`

### Code Style

- Follow Java naming conventions (camelCase for variables/methods, PascalCase for classes)
- Use meaningful class and method names
- Add Javadoc comments for public methods
- Keep methods focused and single-responsibility

## Testing

- Write unit tests for new functionality
- Use JUnit 4 framework
- Place tests in `src/test/java/` matching the source package structure

## Maven Dependencies

Current dependencies are listed in `pom.xml`:
- JUnit 4.13.2 (testing)

Add new dependencies to the `<dependencies>` section in `pom.xml`.
