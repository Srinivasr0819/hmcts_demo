# hmcts_demo
Selenium Maven Java Test Project
Below is a **ready-to-use `README.md` content** you can **copy-paste directly** into your project.
It is written so that **any user (even a beginner)** can understand the project and run it locally.

---

# Selenium Java Automation Framework (Maven + JUnit + POM)

## 📌 Project Overview

This project is a **Selenium automation testing framework** built using **Java**, **Maven**, and **JUnit 5**, following the **Page Object Model (POM)** design pattern.

It automates the **login functionality** of a dummy web application and includes:

* **Positive login test**
* **Negative (login failure) test**

The framework is designed to be **scalable, maintainable, and easy to understand**, making it suitable for learning, interviews, and real-world automation projects.

---

## 🌐 Application Under Test

* **URL:** [https://the-internet.herokuapp.com/login](https://the-internet.herokuapp.com/login)
* **Test Credentials (for framework demonstration):**

  ```
  Username - coming from config.properties: tomsmith
  Password - coming from config.properties: SuperSecretPassword!
  ```

> ⚠️ Note: These credentials are intentionally used for demonstration.
> The negative test validates error handling.

---

## 🛠️ Technologies Used

| Technology                       | Purpose                             |
| -------------------------------- | ----------------------------------- |
| **Java (JDK 11+)**               | Programming language                |
| **Selenium WebDriver 4**         | Browser automation                  |
| **JUnit 5**                      | Test execution framework            |
| **Maven**                        | Build & dependency management       |
| **WebDriverManager**             | Automatic browser driver management |
| **Page Object Model (POM)**      | Test design pattern                 |
| **VS Code / IntelliJ / Eclipse** | IDE support                         |

---



## 📂 Explanation of Each Folder & File

---

### 🔹 `src/main/java`

This folder contains **application-specific logic** such as Page Objects.

#### 📄 `LoginPage.java`

* Implements **Page Object Model**
* Contains:

  * Web element locators
  * Login actions (enter username, password, click login)
* Helps separate **UI logic from test logic**

📌 Purpose: Improves code reusability and maintainability.

---

### 🔹 `src/test/java`

This folder contains **test-related code**.

---

#### 📁 `base`

##### 📄 `BaseTest.java`

* Manages **WebDriver setup and teardown**
* Uses `@BeforeEach` and `@AfterEach`
* Launches and closes the browser for every test

📌 Purpose: Avoids code duplication across test classes.

---

#### 📁 `scripts`

Contains actual **test cases**.

##### 📄 `LoginPositiveTest.java`

* Tests valid login scenario
* Reads data from `config.properties`
* Uses `LoginPage` methods

##### 📄 `LoginNegativeTest.java`

* Tests invalid login scenario
* Verifies error message

📌 Purpose: Keeps all test cases organized in one place.

---

#### 📁 `utils`

##### 📄 `ConfigReader.java`

* Reads values from `config.properties`
* Provides centralized configuration management

📌 Purpose: Avoids hardcoding environment data in tests.

---

### 🔹 `src/test/resources`

Contains **external configuration files**.

#### 📄 `config.properties`

```properties
base.url=https://the-internet.herokuapp.com/login
username=hmctsuname
password=Hmctspwd321
browser=chrome
```

📌 Purpose:

* Easy configuration changes
* Environment-independent execution

---

## 📦 `pom.xml` Explanation

The `pom.xml` is the **heart of the Maven project**.

### 🔹 Key Responsibilities:

* Defines project metadata
* Manages dependencies
* Controls test execution

### 🔹 Important Dependencies:

| Dependency            | Purpose                |
| --------------------- | ---------------------- |
| selenium-java         | Browser automation     |
| junit-jupiter         | JUnit 5 test execution |
| webdrivermanager      | Automatic driver setup |
| maven-surefire-plugin | Runs tests             |
| extentreports         | HTML Reporting purpose |

📌 Maven automatically downloads all required libraries.

---

## ▶️ How to Run This Project Locally

### ✅ Prerequisites

* Java JDK 11+
* Maven
* Chrome browser
* VS Code / IntelliJ / Eclipse

---

### 🔹 Steps to Run

1. **Unzip the project**
2. Open the folder in your IDE
3. Ensure Maven dependencies are downloaded
4. Run from terminal:

   ```bash
   mvn clean test
   ```

OR

* Right-click test class → **Run Test**

---

## ⚠️ Expected Results

| Test Case         | Result                       |
| ----------------- | ---------------------------- |
| LoginPositiveTest | May fail (dummy credentials) |
| LoginNegativeTest | Pass                         |

This behavior is intentional for learning purposes.

---

## ✅ Key Automation Concepts Demonstrated

* Page Object Model (POM)
* Selenium WebDriver
* JUnit lifecycle annotations
* Maven dependency management
* Config-driven execution
* Positive & Negative testing

---

## 🚀 Future Enhancements

* TestNG support
* Extent / Allure reports
* CI/CD integration
* Cross-browser testing
* Data-driven testing

---

## To Run this Project in CI 

CI Prerequisites

The CI agent (Jenkins node / GitHub runner / Azure agent) must have:

Requirement	Version
Java	JDK 11 or higher
Maven	3.6+
Google Chrome	Latest stable
Internet Access	Required (Maven + WebDriverManager)
📦 Source Code Checkout

Clone the repository or extract the ZIP on the CI agent:

git clone <repository-url>
cd selenium-login-automation


OR (for ZIP-based execution):

unzip selenium-login-automation.zip
cd selenium-login-automation

🔧 Environment Setup (CI)
1️⃣ Verify Java
java -version

2️⃣ Verify Maven
mvn -version

▶️ Run All Tests in CI

Execute the following command from the project root:

mvn clean test


This will:

Download dependencies

Launch Chrome in automation mode

Execute all JUnit tests

Generate HTML test report

Return exit code

0 → success

1 → failure

CI pipelines will fail automatically if any test fails.

📊 Test Report in CI
📄 HTML Report Location

After execution, the report is generated at:

test-output/ExtentReport.html

CI Artifact Configuration

DevOps engineers should configure the pipeline to publish this folder as an artifact:

test-output/


This allows test reports to be downloaded after the pipeline run.

