# Selenium UI & API Automation Framework

A lightweight test automation framework combining **UI automation (Selenium WebDriver)** and **API automation (RestAssured)** using **TestNG** and **Maven**.

This project demonstrates a clean separation between framework core and test scenarios, following industry best practices such as Page Object Model (POM) and externalized configuration.

---

## Tech Stack
- Java 21
- Selenium WebDriver 4
- TestNG
- RestAssured
- Maven

---

## Project Structure

src
├── main
│ └── java
│ ├── base # Core Selenium abstractions
│ ├── config # Centralized configuration loader
│ ├── pages # Page Object Model (UI)
│ └── utils # Shared utilities (e.g. screenshots)
│
├── test
│ ├── java
│ │ ├── base # Test lifecycle & hooks
│ │ └── tests
│ │ ├── api # API test scenarios
│ │ └── LoginTest.java
│ └── resources
│ └── config.properties

---

## Key Features
- UI automation using **Page Object Model**
- API automation with **GET & POST** scenarios
- Centralized WebDriver and Wait management
- Externalized configuration via .properties
- Automatic screenshot capture on test failure
- Clear separation of framework logic and test validation

---

## Configuration
Test configuration is managed via:
src/test/resources/config.properties

Example:
```properties
ui.baseUrl=https://www.saucedemo.com
api.baseUrl=https://jsonplaceholder.typicode.com
browser=chrome
timeout.seconds=10
```

---

Run Tests
Run all tests:
`mvn test`
Run a specific test class:
`mvn test "-Dtest=tests.api.UserApiTest"`

---

Notes

This repository focuses on framework design, maintainability, and clarity, rather than exhaustive test coverage.

It is intended as a portfolio and reference implementation for UI + API test automation in Java.







