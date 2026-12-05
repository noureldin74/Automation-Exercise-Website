# Automation Exercise – UI Test Automation Framework

A Java-based UI test automation framework for the [Automation Exercise](https://www.automationexercise.com/) web application. The project uses Selenium WebDriver and TestNG, with a Page Object Model (POM) design and reusable browser, element, validation, logging, and reporting utilities.

## Project Highlights

- **Page Object Model (POM):** Keeps page interactions separate from test scenarios.
- **Reusable browser layer:** Chrome and Edge driver factories with a centralized `GUIDriver` facade.
- **Thread-local WebDriver storage:** Driver instances are managed through `ThreadLocal<WebDriver>`.
- **Reusable interaction utilities:** Dedicated helpers for browser, element, alert, and frame actions.
- **TestNG lifecycle and listeners:** Centralized execution setup, logging, and test-status handling.
- **Validation utilities:** Supports hard and soft assertion workflows.
- **Screenshots and logs:** Screenshot capture helpers and Log4j-based execution logging.
- **Externalized configuration:** Browser/environment and wait settings are stored in properties files.

## Tech Stack

| Technology | Usage |
|---|---|
| Java 23 | Programming language and compiler target |
| Selenium WebDriver 4.43.0 | Browser automation |
| TestNG 7.12.0 | Test organization and execution |
| Maven | Dependency and build management |
| Allure TestNG 2.29.1 | Test reporting integration |
| Log4j 2.26.0 | Execution logging |
| AspectJ 1.9.24 | Allure-related weaving support |
| REST Assured 5.5.6 | Included test-scope dependency |

## Automated Test Coverage

The repository currently includes TestNG test classes covering these application areas:

- User registration
- Login
- Product listing
- Product details
- Shopping cart
- Checkout
- Payment

The scenarios include user/account flows, product selection, cart operations, checkout address verification, and payment-related interactions.

## Framework Structure

```text
src/
├── main/
│   ├── java/com/automationexercices/
│   │   ├── drivers/          # Browser factories and WebDriver management
│   │   ├── listeners/        # TestNG execution and test listeners
│   │   ├── media/            # Screenshot utilities
│   │   ├── pages/            # Page Object classes
│   │   │   └── components/   # Reusable page components
│   │   ├── utils/
│   │   │   ├── actions/      # Browser, element, alert, and frame actions
│   │   │   ├── dataReader/   # Properties configuration reader
│   │   │   └── logs/         # Logging utilities
│   │   ├── validations/      # Hard and soft assertion helpers
│   │   └── FileUtils.java    # File and directory utilities
│   └── resources/
│       ├── environment.properties
│       ├── waits.properties
│       └── log4j2.properties
└── test/
    └── java/com/automationexercices/tests/
        ├── CartTest.java
        ├── CheckoutTest.java
        ├── LoginTest.java
        ├── PaymentTest.java
        ├── ProductDetailsTest.java
        ├── ProductsTest.java
        └── RegisterTest.java
```

## Getting Started

### Prerequisites

- JDK 23
- Maven
- Google Chrome or Microsoft Edge
- IntelliJ IDEA or another Java IDE

### Clone the repository

```bash
git clone https://github.com/noureldin74/Automation-Exercise-Website.git
cd Automation-Exercise-Website
```

### Run the tests

Run the Maven test lifecycle:

```bash
mvn clean test
```

Maven resolves the dependencies declared in `pom.xml` and executes the TestNG tests through Maven Surefire.

## Configuration and Test Artifacts

- Application and environment settings: `src/main/resources/environment.properties`
- Wait settings: `src/main/resources/waits.properties`
- Logging configuration: `src/main/resources/log4j2.properties`
- Test output directory configured in Maven: `test-output/target`
- Screenshot utility output path: `test-output/screenshots/`

Review the properties files and browser setup before running the suite in a different environment.

## Reporting

The project includes the Allure TestNG dependency and AspectJ support for reporting integration. Test execution is managed by TestNG and Maven Surefire. Allure report generation can be performed locally when the Allure command-line tool is installed and the test run has produced Allure result files.

## Notes

- The Maven compiler source and target are currently configured for **Java 23**.
- Chrome and Edge driver factory implementations are present in the framework.
- REST Assured is declared as a test-scope dependency; the repository is primarily structured as a Selenium UI automation project.

## Author

**Nour Eldin Ahmed**

- GitHub: [@noureldin74](https://github.com/noureldin74)
- Repository: [Automation Exercise – Test Automation](https://github.com/noureldin74/Automation-Exercise-Website)
