# TaskFlow — Task Management

Todo-list with Markdown description support.

Personal project for testing technologies.

## Features

- Create, list, complete and remove tasks
- Markdown descriptions with preview (GFM: tables, checkboxes, links, images)
- Dark mode (persisted in localStorage)
- Description expansion on title click

## Prerequisites

- Java 21+
- Maven (or use `./mvnw` included in the project)

## Quick start (development)

```bash
./mvnw spring-boot:run
```

Access http://localhost:8080. Data resets on every restart.

## Quick start (production)

```bash
./mvnw package -DskipTests
java -jar target/todo-list-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

Data persists in `./data/todolist.mv.db`.

## Configuration

Shared config is in `application.properties`.
Each profile has its own file (`application-dev.properties`, `application-prod.properties`).
