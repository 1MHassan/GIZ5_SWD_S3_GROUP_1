# 🧪 Automation Exercise — End-to-End QA & Test Automation Framework

An end-to-end Software Quality Assurance graduation project for the **[Automation Exercise](https://automationexercise.com/)** e-commerce platform, developed as part of the **Digital Egypt Pioneers Initiative (DEPI) — Software Testing Track**.

This repository covers the complete testing lifecycle: **Manual Testing**, **API Testing**, **Bug Reporting**, and **UI Test Automation** built with Java, Selenium WebDriver, TestNG, and Allure Reports.

---

## 📌 Project Scope & Deliverables

1. **Manual Testing & Defect Management**
   - Designed structured manual test cases covering core e-commerce user flows (Registration, Login/Logout, Products, and Cart management).
   - Documented detailed **Bug Reports** (Steps to Reproduce, Actual vs. Expected Results, Severity, and Priority) in Excel/Jira.

2. **API Testing**
   - Designed and executed **API Test Cases** validating REST endpoints, HTTP methods (`GET`, `POST`, `PUT`, `DELETE`), status codes, and response payloads.
   - Logged API defects and edge-case behaviors in a dedicated API Bug Report sheet.

3. **UI Test Automation Framework**
   - Implemented using the **Page Object Model (POM)** design pattern for maintainability and reusability.
   - Built resilient element interactions using Explicit Waits (`WebDriverWait`), dynamic ad-overlay handling, and server-load recovery mechanisms.
   - Integrated **Allure Reports** for visual test execution results and failure diagnostics.

---

## 🛠️ Tech Stack & Tools

| Category | Tools / Technologies |
| :--- | :--- |
| **Programming Language** | Java (JDK 17) |
| **UI Automation** | Selenium WebDriver |
| **Test Framework** | TestNG |
| **Build & Dependency Management** | Maven |
| **Reporting** | Allure Report |
| **API & Manual Testing** | Postman, Microsoft Excel, Jira |
| **Version Control** | Git & GitHub |

---

## 📂 Project Structure

```text
├── src
│   ├── main/java
│   │   └── pages/                 # Page Object Model classes (HomePage, LoginPage, AccountInfoPage, ProductsPage, etc.)
│   └── test/java
│       ├── baseTest/              # BaseTest setup, WebDriver initialization, and teardown
│       └── tests/                 # TestNG test classes (RegistrationTest, LoginTest, CartTest)
├── pom.xml                        # Maven dependencies & plugins (Selenium, TestNG, Allure)
└── README.md
