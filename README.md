# Showroom ERP
### EV Dealership & Showroom Management System

A comprehensive, multi-branch ERP platform designed to manage the complete operations of an Electric Vehicle (EV) showroom and dealership.

The system integrates CRM, sales, purchase, inventory, accounting, service management, customer management and business reporting into one centralized application.

---

## 1. Project Overview

**Showroom ERP** is designed to simplify and automate daily showroom operations across multiple branches of a single company.

The platform will provide centralized management with branch-level operational control, allowing management to monitor business performance, inventory, financial transactions and customer activities.

### Core Objectives

- Centralized business management.
- Multi-branch operations.
- Real-time inventory visibility.
- Integrated CRM and sales workflows.
- Accurate financial and accounting records.
- Complete vehicle lifecycle tracking.
- Service and warranty management.
- Role-based access control.
- Consolidated management reporting.

## 2. Technology Stack

### Backend

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend framework |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database persistence |
| Hibernate | ORM |
| Maven | Build and dependency management |
| Flyway | Database migrations |
| Jakarta Validation | Input validation |
| OpenAPI / Swagger | API documentation |

### Database

- PostgreSQL

### Frontend (Planned)

- React.js
- TypeScript
- Modern responsive UI
- REST API integration

### Testing

- JUnit 5
- Mockito
- Spring Boot Test
- Testcontainers
- MockMvc
- Maven Surefire

## 3. Application Architecture

The application will follow a **Modular Monolith Architecture**.

Each business module will have clearly defined responsibilities and boundaries while sharing the same application and database infrastructure.

The initial system will support one company with multiple branches.

**Multi-tenancy is intentionally excluded.**

### High-Level Structure

```text
Showroom ERP
│
├── Company Management
├── Branch Management
├── Authentication & Authorization
├── User & Role Management
│
├── CRM & Customer Management
├── Sales Management
├── Purchase Management
├── Inventory Management
├── Accounts & Finance
├── Service Management
│
├── Reminder Management
├── Notification Management
├── Reports & Analytics
└── Dashboard
```

## 4. Business Modules

| Module | Main Responsibilities |
|---|---|
| Company | Company profile and configuration |
| Branch | Branches and operational settings |
| Authentication | Login, JWT and security |
| Users & Roles | Employees, roles and permissions |
| Master Data | Products, vehicles, variants, suppliers and tax settings |
| CRM | Leads, enquiries, follow-ups and activities |
| Customers | Customer profiles and history |
| Purchase | Purchase orders, invoices and returns |
| Inventory | Vehicles, spare parts, stock and transfers |
| Sales | Quotations, bookings, invoices and delivery |
| Accounts | Ledger, vouchers, receipts, payments and GST |
| Service | Appointments, job cards, technicians and warranty |
| Reminders | Scheduled business reminders |
| Notifications | In-app, email and external notifications |
| Reports | Branch-wise and consolidated reports |
| Dashboard | Business KPIs and analytics |

## 5. Multi-Branch Management

The application will support multiple branches under one company.

### Key Requirements

- Centralized company administration.
- Multiple operational branches.
- Branch-wise employee access.
- Branch-specific stock.
- Branch-specific sales and purchases.
- Inter-branch stock transfers.
- Branch-wise financial reporting.
- Consolidated management reporting.
- Audit trails for important transactions.

Branch-level access must be enforced on the backend.

## 6. Development Principles

The following principles must be followed throughout development:

1. Maintain clean, readable and maintainable code.
2. Follow SOLID principles where appropriate.
3. Use modular architecture.
4. Keep business logic out of controllers.
5. Use DTOs for API requests and responses.
6. Use service classes for business logic.
7. Use repository classes for persistence.
8. Use database migrations through Flyway.
9. Use `BigDecimal` for monetary calculations.
10. Use proper transaction management.
11. Implement consistent exception handling.
12. Validate all API inputs.
13. Implement pagination and filtering for list APIs.
14. Maintain audit trails for critical operations.
15. Never expose sensitive information in API responses or logs.

## 7. Testing Strategy

Testing is mandatory for every module.

Each module must be tested before it is considered complete.

### Required Testing

- Unit tests.
- Service-layer tests.
- Repository tests.
- API integration tests.
- Request validation tests.
- Exception handling tests.
- Authentication and authorization tests.
- Branch access tests.
- Regression tests.

### Module Completion Criteria

A module can be marked completed only when:

- Implementation is complete.
- Database migrations work.
- API documentation is updated.
- Automated tests pass.
- Existing modules continue to work.
- No known critical defects remain.
- Implementation documentation is updated.

## 8. Development Roadmap

Development will follow a phased approach.

### Phase 1 – Foundation
- Project infrastructure
- Company management
- Branch management
- Authentication
- Users, roles and permissions

### Phase 2 – Master & CRM
- Product master
- Vehicle master
- Spare parts and accessories
- Supplier master
- Customer management
- CRM and follow-ups

### Phase 3 – Business Operations
- Purchase management
- Inventory management
- Stock transfers
- Sales management
- Vehicle delivery

### Phase 4 – Financial Management
- Chart of accounts
- Accounting transactions
- Cash and bank
- Receipts and payments
- GST
- Financial reports

### Phase 5 – Service Operations
- Service appointments
- Job cards
- Technician management
- Warranty
- Service billing

### Phase 6 – Automation & Analytics
- Reminder scheduler
- Notification management
- Dashboard
- Reports
- Business analytics

## 9. Repository Structure

The planned repository structure:

```text
showroom-erp/
│
├── README.md
├── GEMINI.md
├── .gitignore
├── .editorconfig
│
├── docs/
│   ├── architecture/
│   ├── database/
│   ├── api/
│   └── development/
│
├── backend/
│   └── Spring Boot application
│
└── frontend/
    └── React application
```

## 10. Development Workflow

The project will be developed module by module.

Every module follows this workflow:

```text
Requirements
    ↓
Architecture Design
    ↓
Database Design
    ↓
API Design
    ↓
Implementation
    ↓
Unit & Integration Testing
    ↓
Code Review
    ↓
Bug Fixing
    ↓
Module Approval
    ↓
Next Module
```

No module should be considered complete without passing its required tests.

## 11. Current Project Status

**Status:** Initial Setup / Planning

The technology stack and architectural direction have been selected.

Implementation will begin with project infrastructure and foundational modules.

---

## Project Philosophy

Build a reliable, secure, maintainable and scalable showroom management platform.

Prioritize business correctness, data integrity, security and automated testing over unnecessary complexity.
