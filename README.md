# E-Commerce QA Portfolio Project

A complete **Manual + Automation Testing** portfolio project for a demo e-commerce website using:

- **Manual Testing Documentation**
- **Selenium WebDriver**
- **Java**
- **TestNG**
- **Maven**
- **Jenkins**
- **GitHub Actions**

## Application Under Test
This project is configured by default to test the public demo e-commerce site:

- `https://www.saucedemo.com/`

The target URL and credentials are fully configurable through `src/test/resources/config.properties`.

## Project Goals
This repository is designed to help a **Junior QA / Software Testing Engineer** showcase:

- End-to-end understanding of the **STLC**
- Ability to write a **test plan**
- Ability to prepare **test scenarios**, **test cases**, and **bug reports**
- Ability to build a clean **Page Object Model** automation framework
- Ability to execute **manual and automated regression testing**
- Ability to integrate test execution with **CI/CD**

---

## Repository Structure

```text
ecommerce-qa-portfolio/
├── .github/workflows/maven-tests.yml
├── docs/manual/
│   ├── Test_Plan.md
│   ├── Test_Scenarios.md
│   ├── Test_Cases.csv
│   ├── RTM.csv
│   └── Sample_Bug_Reports.md
├── screenshots/
├── src/
│   ├── main/java/com/heba/qa/
│   │   ├── base/
│   │   ├── pages/
│   │   └── utils/
│   └── test/
│       ├── java/com/heba/qa/
│       │   ├── listeners/
│       │   └── tests/
│       └── resources/config.properties
├── .gitignore
├── Jenkinsfile
├── pom.xml
└── testng.xml
```

---

## Manual Testing Coverage

The manual package includes:

- **Test Plan**
- **Test Scenarios**
- **Detailed Test Cases**
- **Requirements Traceability Matrix**
- **Sample Bug Reports**

### Covered Modules
- Login
- Product Listing
- Cart
- Checkout Information
- Checkout Overview
- Checkout Completion
- Menu / Logout
- Negative Testing
- UI / Data Validation

---

## Automation Scope

The automation framework covers:

- Valid login
- Invalid login
- Locked-out user validation
- Product sorting
- Add to cart
- Remove from cart
- Cart badge validation
- Checkout validation
- End-to-end order placement
- Logout flow

---

## Tech Stack

- Java 17
- Maven
- Selenium WebDriver
- TestNG
- WebDriverManager
- Jenkins
- GitHub Actions

---

## How to Run

### 1) Clone the repository
```bash
git clone <your-repo-url>
cd ecommerce-qa-portfolio
```

### 2) Update test configuration if needed
Edit:

```text
src/test/resources/config.properties
```

Default values:
```properties
baseUrl=https://www.saucedemo.com/
browser=chrome
username=standard_user
password=secret_sauce
firstName=Heba
lastName=AlBaw
postalCode=11118
timeout=10
```

### 3) Run tests with Maven
```bash
mvn clean test
```

### 4) Run headless if needed
```bash
mvn clean test -Dheadless=true
```

---

## Jenkins
A sample `Jenkinsfile` is included to execute the automation suite in CI.

## GitHub Actions
A sample workflow is included under:

```text
.github/workflows/maven-tests.yml
```

## Notes for Portfolio Use
You can upload this project directly to GitHub and use it in your CV / LinkedIn as:

**E-Commerce QA Testing Project – Manual & Automation Testing**
- Prepared a complete QA test package including test plan, test cases, RTM, and bug reports.
- Built a Selenium + TestNG automation framework using the Page Object Model.
- Automated critical e-commerce flows including login, cart, checkout, and logout.
- Integrated automated test execution with Jenkins and GitHub Actions.

## Suggested GitHub Repository Name
`ecommerce-qa-portfolio`

## Suggested CV Project Entry
**E-Commerce QA Portfolio Project**  
Built a complete manual and automation testing project for a demo e-commerce application using Selenium WebDriver, Java, TestNG, Maven, and Jenkins. Prepared a full QA test package including test plan, test scenarios, detailed test cases, RTM, and sample bug reports. Automated critical user journeys such as login, cart, checkout, and logout using the Page Object Model.
