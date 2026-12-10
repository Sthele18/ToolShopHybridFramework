# ToolShop Hybrid Automation Framework
Selenium Java Cucumber BDD Automation Framework

**Overview**

The **ToolShop Hybrid Automation Framework** is a web application automation project developed using **Java, Selenium WebDriver, Cucumber BDD, TestNG, Maven, and Page Object Model (POM)**.

The framework is designed to automate key functionalities of the Practice Software Testing application using Behaviour-Driven Development (BDD). Test scenarios are written in Gherkin syntax, making them easy to understand and maintain.

**Application under test:** https://practicesoftwaretesting.com/

## Tech Stack

- **Programming Language:** Java
- **Automation Tool:** Selenium WebDriver
- **BDD Framework:** Cucumber
- **Test Runner:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)
- **IDE:** Eclipse
- **Version Control:** Git and GitHub

## Features Automated

### 1. Login
- Verify login page navigation
- Validate login functionality
- Verify login validation scenarios

### 2. Registration
- Verify registration page navigation
- Validate registration form fields
- Verify mandatory field validations
- Validate registration functionality

### 3. Product Management
- Verify product categories
- Validate category navigation

## Project Structure

```text
ToolShopHybridFramework
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.ToolShopHybridFramework
│   │           │
│   │           ├── base
│   │           │   ├── DriverManager.java
│   │           │   ├── Keyword.java
│   │           │   └── Setup.java
│   │           │
│   │           ├── exceptions
│   │           │   ├── InvalidBrowserError.java
│   │           │   └── NosuchLocatorException.java
│   │           │
│   │           ├── listeners
│   │           │   └── MyListner.java
│   │           │
│   │           ├── pages
│   │           │   ├── CategoriesPage.java
│   │           │   ├── HandToolProductPurchasePage.java
│   │           │   ├── HomePage.java
│   │           │   ├── InvoicePage.java
│   │           │   ├── LoginPage.java
│   │           │   ├── MyAccountPage.java
│   │           │   ├── MyFavoritesPage.java
│   │           │   ├── MyProfilePage.java
│   │           │   └── RegistrationPage.java
│   │           │
│   │           ├── stepdefinitions
│   │           │   ├── LoginSteps.java
│   │           │   └── RegistrationSteps.java
│   │           │
│   │           └── utils
│   │               ├── Locator.java
│   │               ├── TestData.java
│   │               └── WaitFor.java
│   │
│   └── test
│       ├── java
│       │   └── com.runner
│       │       └── Runner.java
│       │
│       └── resources
│           ├── FeatureFiles
│           │   ├── Login.feature
│           │   └── Registration.feature
│           │
│           └── ProductManagement
│               └── Categories.feature
│
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

## Framework Design

The framework follows the **Page Object Model (POM)** design pattern.

- **Base:** Handles browser setup and common framework operations.
- **Pages:** Contains web elements and methods related to application pages.
- **Step Definitions:** Connects Gherkin steps with Java methods.
- **Feature Files:** Contains test scenarios written in Gherkin syntax.
- **Utils:** Contains reusable utility classes.
- **Runner:** Executes Cucumber feature files.

## How to Run the Project

### Prerequisites

Make sure the following are installed:

- Java JDK
- Eclipse IDE
- Maven
- Git

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/Sthele18/ToolShopHybridFramework.git
   ```

2. Import the project into Eclipse as an existing Maven project.

3. Update Maven dependencies:

   ```bash
   mvn clean install
   ```

4. Execute the Cucumber Runner class from Eclipse to run the feature files.

## Version Control

This project is maintained using Git and GitHub.

**Repository:** https://github.com/Sthele18/ToolShopHybridFramework

## Author

Snehal Thele

QA Automation Engineer | Selenium | Java | Cucumber BDD
