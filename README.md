# Selenium Automation Framework

## Project Overview

This project is developed using Java, Selenium WebDriver, TestNG, and Maven.

It contains three automation test modules/scenarios:

1. Login Tests
2. Practice Form Tests
3. Select Menu Tests

## Technologies Used

- Java 21
- Selenium 4.33.0
- TestNG 7.11.0
- Maven
- Chrome Browser

## Prerequisites

- Java 21 installed
- Maven installed
- Google Chrome installed

## How to Execute Tests

Open the terminal in the project root directory.

### 1. Execute Login Tests

```bash
mvn clean test -Dgroups=login
```

### 2. Execute Practice Form Tests

```bash
mvn clean test -Dgroups=form
```

### 3. Execute Select Menu Tests

```bash
mvn clean test -Dgroups=dropdown
```

## Test Execution

- `mvn clean` cleans the previous build files.
- `mvn test` executes the TestNG tests.
- `-Dgroups` specifies which TestNG group to execute.

## Project Structure

```text
selenium-automation-framework
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.automation
│   │           ├── base
│   │           ├── driver
│   │           ├── pages
│   │           └── utils
│   │
│   └── test
│       ├── java
│       │   └── com.automation
│       │       ├── base
│       │       └── tests
│       │
│       └── resources
│           ├── config.properties
│           └── testng.xml
│
├── pom.xml
└── README.md
```