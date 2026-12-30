# Store Module

>**Course project:** This application was built as part of the *Advanced Web Development* course. It is a prototype for learning purposes and is not intended for commercial use or production deployment.

## About the Project

A service for adding and listing grocery stores, built with Spring Boot. It is a backend REST API with no web pages, and stores are kept **in memory**.

## Features

- Add a store with its name, phone number and the localities it serves
- List all stores
- Incomplete stores are rejected
- Layered design: controller, service and DAO, using constructor injection

## Tech Stack

| Layer | Technology |
| --- | --- |
| Language | Java 17 |
| Framework | Spring Boot 3.4 (Spring MVC, Bean Validation) |
| Testing | JUnit 5 |
| Build | Maven (wrapper included) |
| Tools | Eclipse IDE |

## Project Structure

```
src/main/java/com/example/store/
├── controller/   Handles web requests
├── service/      Business logic
├── dao/          Keeps the list of stores
└── model/        Store class, with validation rules
```

## Getting Started

You need JDK 17 or newer.

1. Clone the repository:

   ```bash
   git clone https://github.com/codeprty/store.git
   cd store
   ```

2. In Eclipse, import it as an existing Maven project, right-click the project and select **Maven > Update Project**, then right-click `StoreApplication.java` and select **Run As > Java Application**.

The service runs at `http://localhost:8080`.

## Usage

Try these requests from Git Bash while the application is running:

```bash
# Add a store
curl -i -X POST http://localhost:8080/stores -H "Content-Type: application/json" -d '{"name":"emart","phone_number":"082-123456","localities":["Batu Kawa","Moyan"]}'

# List stores
curl -i http://localhost:8080/stores

# Blank name
curl -i -X POST http://localhost:8080/stores -H "Content-Type: application/json" -d '{"name":"","phone_number":"082-123456","localities":["Batu Kawa"]}'

# No localities
curl -i -X POST http://localhost:8080/stores -H "Content-Type: application/json" -d '{"name":"emart Stutong","phone_number":"082-654321"}'
```

| Test | Expected |
| --- | --- |
| Add a store | 201, `Store added successfully!` |
| List stores | 200, list of stores |
| Blank name | 400 |
| No localities | 400 |

## Running the Tests

In Eclipse, right-click `StoreApplicationTests.java` and select **Run As > JUnit Test**. The tests cover adding and listing a store, a blank name and missing localities.

## Known Limitations

- Stores are lost when the application restarts
- No update or delete
- No authentication
- No front end

## Possible Improvements

- Save stores in a database
- Add update and delete
- Add web pages