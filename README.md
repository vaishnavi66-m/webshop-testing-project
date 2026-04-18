# 🛒 Demo Web Shop Automation Testing Project

## 📌 Overview

This project is an automation testing framework developed for a demo e-commerce web application (Demo Web Shop). It validates key user functionalities using Selenium WebDriver, Cucumber (BDD), and TestNG.

The framework follows the Page Object Model (POM) design pattern to ensure scalability, maintainability, and readability of test scripts.

---

## 🚀 Tech Stack

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Framework:** Cucumber (BDD), TestNG
* **Build Tool:** Maven
* **Design Pattern:** Page Object Model (POM)

---

## ✅ Test Scenarios Covered

The project includes automation of the following functionalities:

1. Add items to cart
2. Remove items from cart
3. Add items to wishlist
4. Change user password
5. Verify updated password login
6. Add and manage user addresses

---

## 📁 Project Structure

```
DemoWebShop/
│── src/
│   ├── main/java/
│   │   ├── pages/          # Page Object classes
│   │   └── utils/          # Utility classes (Driver, Config, Excel, Screenshots)
│   │
│   ├── test/java/
│   │   ├── stepdefinitions/ # Cucumber step definitions
│   │   └── tests/           # Test runner classes
│   │
│   └── test/resources/
│       ├── features/        # Cucumber feature files
│       └── testdata/        # Config & test data
│
│── pom.xml
```

---

## ▶️ How to Run the Project

### Prerequisites

* Java (JDK 8 or above)
* Maven
* Eclipse / IntelliJ IDE
* Chrome Browser

### Steps

1. Clone the repository:

   ```
   git clone https://github.com/your-username/webshop-testing-project.git
   ```

2. Open the project in your IDE

3. Install dependencies:

   ```
   mvn clean install
   ```

4. Run the test:

   * Execute `TestRunner.java`
   * OR run using Maven:

     ```
     mvn test
     ```

---

## 📊 Key Features

* BDD-based test execution using Cucumber
* Modular and reusable Page Object Model
* External test data handling using Excel
* Screenshot capture for test execution
* Configurable test environment

---

## 📸 Sample Output

(Screenshots of test execution can be found in the `screenshots` folder)

---

## 👩‍💻 Author

Vaishnavi

---

## ⭐ Notes

This project is created for learning and demonstrating automation testing skills for QA roles.
