# Almatar Website Automation Testing Framework

## 📌 Project Overview

This project is an end-to-end UI automation testing framework developed for the Almatar travel booking website using Java, Selenium WebDriver, and TestNG.

The framework automates real user journeys across different modules of the website, including flights, hotels, language settings, currency changes, and informational pages.

The project was built to demonstrate practical experience in designing scalable and maintainable automation frameworks following industry best practices.

---

## 🚀 Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Maven
* WebDriverManager
* Extent Reports
* Page Object Model (POM)
* Git & GitHub

---

## 🏗️ Framework Architecture

The framework follows the **Page Object Model (POM)** design pattern to separate page elements from test logic, improving maintainability and reusability.

### Project Structure

```text
src
├── test
│   ├── java
│   │   ├── Pages
│   │   ├── TestCases
│   │   └── Utilities
│
├── Reports
├── Screenshots
└── pom.xml
```

---

## 🧪 Automated Test Scenarios

The framework covers the following scenarios:

### ✈️ Flights Module

* Flights tab validation
* One-way flight search
* Airline selection validation

### 🏨 Hotels Module

* Hotel search
* Hotel filters
* Hotel amenities validation

### 🌍 Website Settings

* Language switching
* Currency change

### 📱 Other Features

* Download App functionality
* About Us page validation
* Contact Us page validation
* Social media links validation

---

## ⚙️ Prerequisites

Before running the project, install:

* Java JDK
* Maven
* Git
* IntelliJ IDEA or Eclipse

---

## ▶️ How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY_NAME.git
```

### 2. Open the project

Import the project into IntelliJ IDEA or Eclipse.

### 3. Install dependencies

```bash
mvn clean install
```

### 4. Execute the test suite

Run the desired TestNG test classes.

---

## 📊 Reporting

The framework generates Extent Reports after execution.

Reports can be found inside:

```text
Reports/
```

Failed test screenshots are automatically stored inside:

```text
Screenshots/
```

---

## 🎯 Project Objectives

* Build a maintainable automation testing framework.
* Automate real-world travel booking scenarios.
* Apply Page Object Model design principles.
* Improve software quality through automated testing.
* Practice industry-standard testing tools and frameworks.

---

## 🔮 Future Improvements

Potential enhancements include:

* CI/CD integration (GitHub Actions or Jenkins)
* Cross-browser testing
* Parallel execution
* Docker integration
* Data-driven testing

---

## 👨‍💻 Author

Mohammed Magdy

Software Testing Enthusiast | Automation Testing | Java | Selenium | TestNG

Passionate about software quality assurance and continuously improving automation testing skills through hands-on projects and real-world applications.
