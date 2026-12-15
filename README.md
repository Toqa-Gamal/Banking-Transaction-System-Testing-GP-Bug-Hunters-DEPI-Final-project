# 🐞 Bug Hunters | The Power of Testing

## Banking Transaction System Testing

**Digital Egypt Pioneers Initiative (DEPI) — Software Testing Track**  
Graduation Project · December 2026

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img alt="Selenium" src="https://img.shields.io/badge/Selenium-WebDriver-43B02A?style=for-the-badge&logo=selenium&logoColor=white">
  <img alt="Jira" src="https://img.shields.io/badge/Jira-Test%20Management-0052CC?style=for-the-badge&logo=jira&logoColor=white">
  <img alt="API Testing" src="https://img.shields.io/badge/API-Testing-FF6C37?style=for-the-badge&logo=postman&logoColor=white">
</p>

## Table of Contents

- [Project Overview](#project-overview)
- [Project Objectives](#project-objectives)
- [Project Deliverables](#project-deliverables)
- [System Architecture](#system-architecture)
- [Testing Scope](#testing-scope)
- [Testing Results](#testing-results)
- [Technology Stack](#technology-stack)
- [Repository Structure](#repository-structure)
- [Getting Started](#getting-started)
- [Team Contributions](#team-contributions)
- [Project Timeline](#project-timeline)
- [Final Deliverables](#final-deliverables)
- [Future Improvements](#future-improvements)
- [Acknowledgments](#acknowledgments)

## Project Overview

Bug Hunters is a collaborative software testing graduation project combining application development, database handling, manual testing, UI automation, static testing, API validation and defect management.

| System | Scope |
| --- | --- |
| Java Banking Transaction System | Console-based banking application, business logic, SQLite persistence and code review |
| [Demo Web Shop](https://demowebshop.tricentis.com/) | Requirements-based manual testing and Selenium UI automation |
| Pet API | API request and response validation using Swagger UI and Postman |

Jira supports test management, defect reporting and requirements traceability. GitHub supports version control and collaboration. Selenium tests target Demo Web Shop, not the Java banking application; API tests target the separate Pet API.

## Project Objectives

- Implement core banking operations and persistent transaction records.
- Review input validation, exception handling and business rules.
- Design and execute tests against functional requirements.
- Automate web test scenarios using reusable page objects.
- Validate API behavior and document defects with reproducible evidence.
- Maintain traceability between requirements, test cases and reported issues.

## Project Deliverables

| ID | Deliverable |
| --- | --- |
| D01 | Java banking application |
| D02 | SQLite database handling |
| D03 | Manual test cases |
| D04 | Static testing and code review |
| D05 | Selenium automated tests |
| D06 | API testing (Swagger UI / Postman) |
| D07 | Jira test tracking |

## System Architecture

### Banking Application

```text
Command-Line Interface
        |
        v
BankService (Business Logic)
        |
        v
DatabaseManager (JDBC)
        |
        v
SQLite Database
```

Core operations: create account, deposit, withdraw, balance inquiry and transaction history.

The database contains accounts and transactions, with a one-to-many relationship. The Java application separates models, services, database access and custom exceptions.

### Web Automation

```text
TestNG Test Cases -> Page Objects -> Selenium WebDriver -> Demo Web Shop
```

### API Testing

```text
Swagger UI / Postman -> Pet API Requests -> Response Validation
```

## Testing Scope

| Module | Requirements | Functional Areas |
| --- | --- | --- |
| Account & Access | REQ-01–03 | Registration, login/logout, account management |
| Catalog & Discovery | REQ-04–07 | Catalog, sorting, display, search, wishlist, comparison, reviews |
| Shopping Cart | REQ-08 | Cart management, quantities, totals, coupons and shipping |
| Checkout | REQ-09–10 | Checkout process, order confirmation and history |
| Engagement | REQ-11 | Newsletter, contact us and email a friend |

### Testing Approach

- **Manual testing:** requirements analysis, test design, peer review, execution and defect reporting.
- **Automation testing:** Java, Selenium WebDriver, TestNG, Maven and Page Object Model.
- **Static testing:** source code review and identification of potential defects.
- **API testing:** request execution and response validation.
- **Test management:** Jira tasks, test cases, defect reports and traceability.

## Testing Results

The following figures reflect the reported final project results, not a new execution of the tests.

| Metric | Manual Testing | Automation Testing |
| --- | ---: | ---: |
| Total recorded tests | 209 | 166 |
| Passed | 185 | 118 |
| Failed | 24 | 44 |
| Skipped | 0 reported | 4 |
| Pass rate | 88.52% | 71.08% |

- Automation execution time: **25 minutes 48 seconds**.
- Reported issue records: **41** (not necessarily unique defects).
- Recorded Jira items: **302**.

Automation failures may include application defects, test implementation issues or environmental limitations; they should be investigated individually.

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 17 | Banking application development |
| SQLite & JDBC | Persistent storage and database connectivity |
| Maven | Dependency management and build |
| Selenium WebDriver | Browser automation |
| TestNG | Automated test execution |
| Page Object Model | Reusable UI automation structure |
| IntelliJ IDEA | Development environment |
| Swagger UI & Postman | API testing |
| Jira | Test management and defect tracking |
| Git & GitHub | Version control and collaboration |

## Repository Structure

### Main Branch

```text
.
├── BankSystem/
│   ├── pom.xml
│   ├── bank.db
│   └── src/main/java/com/bank/
│       ├── Main.java
│       ├── db/
│       ├── exception/
│       ├── model/
│       └── services/
├── DEMO_Manual_Testing/
│   └── DEMO Manual testing/
│       ├── Jira_Work/
│       ├── Our_Work_Sample/
│       └── SRS/
├── Final_Deliverables-20261210T203450Z-1-001.zip
└── README.md
```

- [Banking application source](BankSystem/)
- [Manual testing evidence](DEMO_Manual_Testing/)
- [Jira exports and dashboard](DEMO_Manual_Testing/DEMO%20Manual%20testing/Jira_Work/)
- [Testing evidence samples](DEMO_Manual_Testing/DEMO%20Manual%20testing/Our_Work_Sample/)

### Automation Branches

| Branch | Focus |
| --- | --- |
| [automation](https://github.com/Toqa-Gamal/Banking-Transaction-System-Testing-GP-Bug-Hunters-DEPI-Final-project/tree/automation) | Catalog & Search automation |
| [Automation-Registration](https://github.com/Toqa-Gamal/Banking-Transaction-System-Testing-GP-Bug-Hunters-DEPI-Final-project/tree/Automation-Registration) | Registration and account automation |
| [Automation-Shopping-Cart](https://github.com/Toqa-Gamal/Banking-Transaction-System-Testing-GP-Bug-Hunters-DEPI-Final-project/tree/Automation-Shopping-Cart) | Shopping cart automation |
| [Automation-Checkout](https://github.com/Toqa-Gamal/Banking-Transaction-System-Testing-GP-Bug-Hunters-DEPI-Final-project/tree/Automation-Checkout) | Checkout automation |

The automation projects are maintained in separate branches rather than represented as directories on main.

## Getting Started

### Prerequisites

- JDK 17 for the banking application
- Apache Maven
- Git
- A supported web browser for UI automation

### Clone the Repository

```bash
git clone https://github.com/Toqa-Gamal/Banking-Transaction-System-Testing-GP-Bug-Hunters-DEPI-Final-project.git
cd Banking-Transaction-System-Testing-GP-Bug-Hunters-DEPI-Final-project
```

### Run the Banking Application

```bash
cd BankSystem
mvn clean compile
mvn exec:java -Dexec.mainClass=com.bank.Main
```

Alternatively, open the Maven project in IntelliJ IDEA and run `com.bank.Main`. Use a local test database when experimenting with banking operations.

### Run Catalog & Search Automation

From the repository root:

```bash
git switch automation
cd Member2DemoWebShopAutomation
mvn test
```

Review the branch's `pom.xml`, `testng.xml` and browser configuration before execution. Other automation modules are available through their respective branches.

## Team Contributions

| Team Member | Team Identity | Assigned Manual & Automation Scope |
| --- | --- | --- |
| Toqa Gamal | 🌸 Blossom — Team Leader | REQ-09, 10, 11: Checkout, order confirmation and engagement |
| Nada Ahmed | 🩵 Bubbles | REQ-04, 05, 06: Catalog, search, wishlist and comparison |
| Sojod Assaf | 💚 Buttercup | REQ-01, 02, 03: Registration, login/logout and account management |
| Maria Amgad | 💜 Bliss | REQ-07, 08: Product reviews and shopping cart |

All four members collaborated on the Java Banking Transaction System and shared project activities, including testing, code review, documentation and version control. Toqa coordinated the team and owned API testing.

## Project Timeline

Official DEPI submission milestones (not verified actual start or completion dates):

| Phase | Due Date |
| --- | --- |
| Project Planning & Management | 16 October 2026 |
| Literature Review | 16 October 2026 |
| Requirements Gathering | 16 October 2026 |
| System Analysis & Design | 6 November 2026 |
| Implementation | 30 November 2026 |
| Final Presentation & Testing Reports | 4 December 2026 |

## Final Deliverables

[Download the final deliverables archive]([Final_Deliverables-20261210T203450Z-1-001.zip](https://drive.google.com/drive/folders/1poPkpFA8742qxORsfvwbAm3exS60jgoT)).

The final documentation package prepared by the team includes the project report, presentation, project infographic, team contributions and project timeline. The archive is currently the available link on the main branch.

## Future Improvements

- Expand automated regression coverage and investigate failed tests.
- Increase API scenario coverage, including negative and boundary cases.
- Improve transaction consistency and monetary precision in the banking application.
- Integrate continuous integration workflows for automated test execution.
- Strengthen reporting and requirements traceability.

## Acknowledgments

Special thanks to **Eng. Ahmed Ghaly — Senior QA Engineer and Project Supervisor** for his guidance and support throughout the project.

We also thank the **Digital Egypt Pioneers Initiative (DEPI)** and the Ministry of Communications and Information Technology for this learning opportunity.

---

<p align="center"><b>Bug Hunters 🐞 | The Power of Testing</b><br>One team. Multiple testing perspectives. One shared commitment to quality.</p>
