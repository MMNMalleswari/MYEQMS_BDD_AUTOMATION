# MYEQMS BDD Automation

## Project Overview

This project automates selected Document Control workflows of the My-eQMS application using Selenium WebDriver and Cucumber BDD framework.

The project follows the Page Object Model (POM) design pattern to improve code organization, readability, and maintainability.

## Technologies Used

- Java
- Selenium WebDriver
- Cucumber (BDD)
- Gherkin
- Maven
- JUnit
- IntelliJ IDEA
- Git and GitHub

## Project Structure

```text
MYEQMS_BDD_AUTOMATION/
│
├── pom.xml
├── .gitignore
│
└── src/
    ├── main/
    │   └── java/
    │
    └── test/
        ├── java/
        │   └── com/myeqms/
        │       ├── base/
        │       │   └── BaseClass.java
        │       ├── pages/
        │       │   ├── DocumentControlPage.java
        │       │   └── DocumentsWorkspacePage.java
        │       ├── runners/
        │       │   └── TestRunner.java
        │       └── stepdefinitions/
        │           └── DocumentControlSteps.java
        │
        └── resources/
            └── features/
                ├── DocumentControl.feature
                └── DocumentControlComprehensive.feature
```

## Automated Test Scenarios

The project includes scenarios covering:

- Opening the My-eQMS try page.
- Navigating to the Document Control section.
- Verifying the Document Control workspace.
- Handling browser navigation and multiple tabs.
- Verifying department filters.
- Selecting department values such as QA, QMS, and MFG.
- Searching within the document workspace.
- Capturing screenshots during test execution.

## Framework Implementation

- **BaseClass:** Handles WebDriver setup and browser teardown.
- **Page Classes:** Maintain web elements and page-level actions.
- **Step Definitions:** Connect Gherkin steps with Selenium automation code.
- **Feature Files:** Describe test scenarios in readable Gherkin syntax.
- **TestRunner:** Configures and executes Cucumber test scenarios.
- **Hooks:** Manage setup and teardown operations around scenarios.

## Prerequisites

- Java JDK 21
- Maven
- IntelliJ IDEA
- Google Chrome browser

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/MMNMalleswari/MYEQMS_BDD_AUTOMATION.git
```

2. Open the project in IntelliJ IDEA.

3. Allow Maven to download the required dependencies.

4. Open `TestRunner.java`.

5. Run the test runner to execute the configured Cucumber scenarios.

Alternatively, execute:

```bash
mvn test
```

## Test Reports

Cucumber reporting is configured in the TestRunner to generate HTML and JSON reports.

Screenshots are captured during test execution and stored under the Maven `target` directory.

## Repository

GitHub: https://github.com/MMNMalleswari/MYEQMS_BDD_AUTOMATION

---

**Project:** My-eQMS BDD Automation
**Framework:** Selenium + Cucumber BDD
**Language:** Java