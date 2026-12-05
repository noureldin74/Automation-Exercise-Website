# Automation Exercise Website – Test Automation

A Java-based UI test automation project for the Automation Exercise website, using Selenium WebDriver and TestNG.

## Overview

This project automates web application scenarios using a Page Object Model (POM)-oriented structure. It separates page classes, reusable browser and element actions, test classes, and supporting utilities.

## Technologies & Tools

- Java (Maven compiler configured for Java 23)
- Selenium WebDriver 4.43.0
- TestNG 7.12.0
- Maven
- REST Assured 5.5.6 (dependency included)
- Allure TestNG 2.29.1
- Log4j 2
- AspectJ

## Project Structure

```text
src/
├── main/
│   ├── java/com/automationexercices/
│   │   ├── drivers/          # Browser and WebDriver management
│   │   ├── listeners/        # TestNG listeners
│   │   ├── media/            # Screenshot management
│   │   ├── pages/             # Page Object classes
│   │   │   └── components/   # Reusable page components
│   │   ├── utils/             # Waits, actions, readers, and logging
│   │   └── validations/      # Assertions and verification helpers
│   └── resources/             # Environment, waits, and logging properties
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

## Covered Test Areas

The current test source includes test classes for:

- Registration
- Login
- Product listing and product details
- Cart
- Checkout
- Payment

## Prerequisites

- JDK 23
- Maven
- Google Chrome and/or Microsoft Edge
- An IDE such as IntelliJ IDEA

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/noureldin74/Automation-Exercise-Website.git
   ```

2. Open the project in your IDE.
3. Ensure JDK 23 and Maven are configured.
4. Allow Maven to download the dependencies defined in `pom.xml`.

## Run Tests

Run the test suite with Maven:

```bash
mvn clean test
```

## Test Results

TestNG execution output is generated through Maven Surefire. Allure TestNG is included as a reporting dependency; configure or run the Allure reporting workflow according to your local setup.

## Author

**Nour Eldin Ahmed**

- GitHub: [@noureldin74](https://github.com/noureldin74)
