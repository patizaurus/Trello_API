# Trello API Testing Automation Framework

This repository contains an automated API testing framework designed to validate the **Trello API** CRUD operations. Built using **Java**, **RestAssured**, and **TestNG**.

---

## 🛠️ Tech Stack & Dependencies

The project relies on the following core tools managed via Maven:
* **Language:** Java 8
* **API Client:** RestAssured (v5.0.0) for constructing and executing HTTP requests.
* **Test Runner:** TestNG (v7.6.0) to manage test execution and assertions.
* **Assertions:** AssertJ (v3.4.1) for readable, fluent assertions.
* **Data Serialization:** Jackson Databind (v2.12.1) for converting Java Objects to JSON (and vice versa).
* **Mock Data Generation:** Datafaker (v2.4.0) to dynamically generate realistic runtime testing data.
* **Reporting:** Allure Report (v2.23.0) for professional, detailed HTML test logs and execution history.
* **Logging:** SLF4J (Simple) for lightweight console output management.

---

## 📂 Project Structure

The project code follows a modular architecture separating data layers, utilities, and tests:
```text
Trello_API/
├── .idea/                      # IntelliJ configuration files
├── allure-results/             # Generated Allure test execution logs
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── pojo/           # Plain Old Java Objects
│   │       │   ├── board/
│   │       │   │   ├── BoardDetails.java
│   │       │   │   ├── LabelNames.java
│   │       │   │   ├── Limits.java
│   │       │   │   ├── Preferences.java
│   │       │   │   └── SwitcherView.java
│   │       │   └── user/
│   │       │       └── User.java
│   │       └── utility/        # Reusable helpers and setup components
│   │           ├── BaseTest.java             # Test initialization
│   │           ├── TrelloBoardAssertions.java # Custom AssertJ and TestNG validations
│   │           ├── TrelloConfig.java          # Configuration, Environment, and Base URL reader
│   │           ├── TrelloDataGenerator.java   # Wrapper for Datafaker data generation
│   │           └── TrelloRestClient.java      # Wrapper layer for RestAssured client calls
│   └── test/
│       └── java/               # Test suites executing CRUD operations
│           ├── CreateBoardTest.java
│           ├── DeleteBoardTest.java
│           ├── UpdateBoardTest.java
│           └── ViewBoardTest.java
├── target/                     # Compiled binaries and build outputs
├── .gitignore                  # Git untracked file configurations
├── full.xml                    # TestNG suite XML configuration
└── pom.xml                     # Maven project configuration file
```

---

## 🚀 Getting Started

# Prerequisites
- Ensure you have Java JDK 8 installed on your system.
- Ensure Apache Maven is installed and configured in your environment variables.
- Obtain a valid Trello API Key and Token from the Trello Developer Portal.

---

## 🔑 Authentication Configuration
Before running the tests, supply your Trello developer credentials inside your local configuration files or system environment variables (referenced inside TrelloConfig.java):

- trello.api.key
- trello.api.token

---

## 🏃 Execution Commands
Run All Tests via Maven
To trigger the entire CRUD testing suite through the command line, run:

```text
mvn clean test
```

Run Specific Test Suites via TestNG Suite Xml
To execute a specific breakdown configured inside your suite layout xml:

```text
mvn test -DsuiteXmlFile=full.xml
```

---

## 📊 Test Reporting (Allure)
The framework has fully integrated Allure Report capabilities to keep track of test execution statuses step by step.

1. Generate and Open the HTML Report locally:

```text
allure serve allure-results
```
2. Reviewing Results:
The browser will open an interactive dashboard showing breakdown metrics, test steps, payload logs from TrelloRestClient, and explicit failure logs if a validation mismatch happens within TrelloBoardAssertions.
