# SauceDemoProject

Automated testing project for the **SauceDemo** web application  
This repository contains a Selenium-based Java test suite that verifies key functionality on the SauceDemo application (https://www.saucedemo.com). Tests are built with **Maven** and designed to be maintainable, reliable, and easy to extend.

## 📌 Project Overview

The goal of this project is to automate end-to-end testing of core user flows on the SauceDemo sample e-commerce site. It provides:

✔ Login validation  
✔ Product listing and sorting tests  
✔ Cart operations (add/remove)  
✔ Checkout flow verification  
✔ Cross-browser testing support (configurable through WebDriver)

## 🧪 Technology Stack

| Technology | Version / Use |
|------------|---------------|
| Java | Primary programming language |
| Selenium WebDriver | Web UI automation |
| Maven | Dependency & build tool |
| TestNG / JUnit | Test execution framework |
| GitHub Actions | CI/CD |

## 📁 Project Structure

```text
├── .gitignore
├── pom.xml
├── src
│   └── test
│       └── java
│           └── (test packages & classes)
└── README.md
Tests are located under src/test/java, built with Maven and structured by feature or test type.

🚀 Getting Started
Prerequisites
Make sure you have the following installed:

Java JDK 8+

Maven

WebDriver (e.g., ChromeDriver in your PATH)

Installation
Clone the repository

bash
Copy code
git clone https://github.com/ivana-bit/SauceDemoProject.git
cd SauceDemoProject
Install dependencies

bash
Copy code
mvn clean install
Running Tests
Run all automated tests:
bash
Copy code
mvn test
Run a specific test class:
bash
Copy code
mvn test -Dtest=ClassName
Run using TestNG suite (if configured):
bash
Copy code
mvn test -DsuiteXmlFile=testng.xml
📊 Reporting (Optional)
If you are using test reports like Allure, run:

bash
Copy code
allure serve target/allure-results/
🛠️ Supported Test Scenarios
Typical scenarios included:

✅ Valid login

❌ Invalid login

✅ Add items to cart

🛒 Remove items

📦 Checkout flow

🔎 View product details

(Adjust this list as per your actual classes and methods.)

🤝 Contributing
Contributions are welcome! If you’d like to improve the framework, add tests, or enhance reporting:

Fork the repository

Create a new feature branch

Commit your changes

Send a Pull Request

📜 License
Add your license information here (e.g., MIT, Apache 2.0) if applicable.

🚀 Happy testing!