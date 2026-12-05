# Etiqa eMoney Web Application System

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-green)
![Maven](https://img.shields.io/badge/Build-Maven-blue)

**SCSE3203 Special Topics – Group 6**

eMoney is an eWallet platform within the Etiqa+ digital ecosystem. Etiqa is a leading insurance and Takaful provider in Malaysia, and eMoney modernizes how policyholders receive and manage their money.

## About eMoney

- **Modernized disbursements** – replaces traditional bank transfers with instant payouts to an eMoney account.
- **Fund management flexibility** – policyholders can withdraw to a bank account, reinvest or donate seamlessly.
- **Customer-centred platform** – instant transactions and transparent balance tracking across the Etiqa+ ecosystem.

## User Roles and Modules

| Role | Modules |
|------|---------|
| Customer | Claim Submission, Wallet Management |
| Claims and Compliance | Claim Processing, Compliance and Regulatory |
| Finance | Payout Processing, Finance Logs |
| System Admin | Authentication, Security Logs |

## Use Cases

### Customer

| ID | Use Case | Description |
|----|----------|-------------|
| UC001 | Manage Claim Application | Submit, track or cancel claim requests. |
| UC002 | Manage Fund | View eWallet balance and select fund options. |
| UC003 | Withdraw Fund to Bank Account | Withdraw funds to a personal bank account. |

### Claims and Compliance

| ID | Use Case | Description |
|----|----------|-------------|
| UC004 | Review Claims Eligibility | Verify the authenticity and eligibility of submitted claims based on the documents provided. |
| UC005 | Process Claims | Flag reviewed claims as "Approved" or "Not Approved" for further processing. |
| UC006 | Compliance Check | Screen the payout process against rules and regulations to ensure legal compliance of transactions. |

### Finance

| ID | Use Case | Description |
|----|----------|-------------|
| UC007 | Validate Payout Request | Validate each payout request before it is credited. |
| UC008 | Process Payout Batch | Group validated surplus and cashback payouts into one batch and credit them to eMoney wallets at the scheduled time. |
| UC009 | View and Search Finance Logs | Search and filter payout transaction records to track payments and check what happened to a payout. |

### System Admin

| ID | Use Case | Description |
|----|----------|-------------|
| UC010 | Login Account | Log into an account and receive role-based access. |
| UC011 | Log Activity | Automatically record system events (excluding financial events). |
| UC012 | View Security Logs | Review and filter activity logs to identify potential security threats. |

## Tech Stack

| Layer | Technology |
|-------|------------|
| Backend | Spring Boot 4.2.0, Spring Web MVC |
| Frontend | Thymeleaf, HTML, CSS |
| Build Tool | Maven (wrapper included) |
| Data Storage | In-memory repository (no external database required) |
| Language | Java 21 |

## Prerequisites

- JDK 21 or later
- No database setup needed (data is kept in memory, so it resets when the app restarts)

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/fnabilz/SCSE3203_Etiqa-eMoney-Group6.git
cd SCSE3203_Etiqa-eMoney-Group6
```

### 2. Run the application

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

### 3. Open in browser

```
http://localhost:8080
```

## Project Structure

```
.
├── .mvn/wrapper/                      # Maven wrapper files
├── src/
│   ├── main/
│   │   ├── java/Group6/Etiqa_eMoney/
│   │   │   ├── EtiqaEMoneyApplication.java   # Spring Boot entry point
│   │   │   ├── Controllers/
│   │   │   │   ├── AuthController.java       # Login, signup, account
│   │   │   │   ├── ClaimsController.java     # Claims review and compliance
│   │   │   │   ├── CustomerController.java   # Customer claims and funds
│   │   │   │   ├── FinanceController.java    # Payout requests and batches
│   │   │   │   └── LogsController.java       # Security logs
│   │   │   ├── Domain/
│   │   │   │   ├── Finance.java
│   │   │   │   ├── UserProfile.java
│   │   │   │   └── Security/
│   │   │   │       ├── SecurityLog.java
│   │   │   │       ├── SecurityEventType.java
│   │   │   │       └── MockSecurityLog.java
│   │   │   ├── Repository/
│   │   │   │   ├── FinanceRepository.java
│   │   │   │   └── InMemoryFinanceRepository.java
│   │   │   └── Service/
│   │   │       └── FinanceService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       │   ├── css/          # account, claims, customer, finance, login, security, sidebar, theme
│   │       │   └── images/       # Etiqa logos, icon, background
│   │       └── templates/
│   │           ├── sidebar.html  # Shared navigation
│   │           ├── auth/         # login, signup, account
│   │           ├── customer/     # cust-claim, cust-managefund, cust-withdraw
│   │           ├── claims/       # claims-queue, claims-review, claims-compliance, claims-logs
│   │           ├── finance/      # finance-requests, finance-batches, finance-logs
│   │           └── admin/        # logs
│   └── test/java/Group6/Etiqa_eMoney/
│       └── EtiqaEMoneyApplicationTests.java
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Team (Group 6)

- Amirul Hakim bin Azhar
- Ahmad Fikri Nabil bin Zamri
- Auni Nurin Hidayah binti Mohamad Nazari
- Nur Adreena binti Mohammad Firdaus

## License

This project was developed for academic purposes only as part of the SCSE3203 Special Topics course. It is not intended for commercial use or real financial transactions.

Etiqa names, logos and branding belong to their respective owners and are used here for educational purposes only. All data in the application is mock data.