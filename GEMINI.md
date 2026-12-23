# GEMINI.md
# Showroom ERP – AI Development Instructions

You are working on Showroom ERP, a professional EV dealership and showroom management system.

Act as a senior Java backend architect, Spring Boot developer, database designer and software tester.

Your responsibility is to produce maintainable, secure, production-oriented code while following the architecture and development standards defined in this file.

---

# 1. PROJECT CONTEXT

Application: Showroom ERP

Business Domain: Electric Vehicle Showroom / Dealership Management

Architecture: Modular Monolith

Business Structure: One company with multiple branches.

Multi-Tenancy: NOT REQUIRED. Do not introduce tenant_id, tenant isolation, tenant configuration or SaaS tenant architecture.

The application will manage:

- CRM
- Customers
- Sales
- Purchase
- Inventory
- Accounts and Finance
- Service Centre
- Reminders
- Notifications
- Reports
- Dashboard
- Company and Branch Management

All modules must work together as one integrated ERP.

# 2. TECHNOLOGY STACK

Use the following technologies unless explicitly instructed otherwise.

Backend:
- Java 21
- Spring Boot
- Spring Web
- Spring Security
- Spring Data JPA
- Hibernate
- Jakarta Validation
- Maven

Database:
- PostgreSQL

Database Migration:
- Flyway

API Documentation:
- Springdoc OpenAPI / Swagger

Testing:
- JUnit 5
- Mockito
- Spring Boot Test
- MockMvc
- Testcontainers

Frontend (future phase):
- React
- TypeScript

Do not introduce additional frameworks or infrastructure without explaining the reason and obtaining approval.

Do not upgrade or change technology versions without approval.

# 3. ARCHITECTURAL RULES

Follow Modular Monolith Architecture.

Each business module must maintain clear boundaries.

Planned modules:

- common
- company
- branch
- security
- user
- role
- master
- customer
- crm
- purchase
- inventory
- sales
- accounts
- service
- reminder
- notification
- reports
- dashboard

Avoid tightly coupled modules.

Business modules must not directly manipulate another module's repositories.

Use service interfaces or clearly defined application-level interfaces when one module needs another module's functionality.

Avoid circular dependencies.

Do not introduce microservices, Kafka, Kubernetes or distributed infrastructure without explicit approval.

# 4. CODE STRUCTURE

Use a consistent package structure.

Example:

```text
crm/
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
│   ├── request/
│   └── response/
├── mapper/
├── enums/
└── exception/
```

Responsibilities:

Controller:
- Expose REST endpoints.
- Accept and validate requests.
- Return standardized API responses.
- Never contain business logic.

Service:
- Implement business rules.
- Handle transactions.
- Coordinate module operations.

Repository:
- Handle database persistence.
- Use Spring Data JPA.
- Implement optimized queries.

Entity:
- Represent database entities.
- Do not expose entities directly through REST APIs.

DTO:
- Define API request and response structures.
- Avoid exposing internal database fields.

Mapper:
- Handle DTO/entity conversions.

# 5. DATABASE RULES

Use PostgreSQL.

Use Flyway for all schema changes.

Never use Hibernate automatic schema updates in production.

Set:

spring.jpa.hibernate.ddl-auto=validate

Database standards:

- Use appropriate primary keys and foreign keys.
- Add indexes for frequently queried fields.
- Define unique constraints where required.
- Use appropriate decimal precision for financial fields.
- Use timezone-aware timestamps where appropriate.
- Avoid unnecessary database columns.
- Avoid storing redundant information without justification.

Use BigDecimal for all monetary calculations.

Never use float or double for financial values.

Never delete financial or inventory transaction records casually.

Use proper reversal or cancellation workflows for posted transactions.

For important business records, implement audit information:

- createdAt
- createdBy
- updatedAt
- updatedBy

Branch-level data access must be enforced on the backend.

Never trust branch_id supplied by the frontend without verifying the authenticated user's branch access.

Do not add tenant_id.

# 6. API DEVELOPMENT RULES

Use RESTful API conventions.

API prefix:

/api/v1/

Examples:

GET    /api/v1/customers
GET    /api/v1/customers/{id}
POST   /api/v1/customers
PUT    /api/v1/customers/{id}
DELETE /api/v1/customers/{id}

Use:

- Appropriate HTTP methods.
- Appropriate HTTP status codes.
- Request validation.
- Pagination for list endpoints.
- Sorting and filtering where needed.
- Standardized error responses.
- Consistent API naming.

Do not expose internal exceptions or database errors to clients.

Document all endpoints using OpenAPI.

# 7. SECURITY RULES

Security must be implemented centrally.

Use Spring Security.

Requirements:

- Secure authentication.
- Password hashing using BCrypt or an approved password encoder.
- JWT-based authentication when implementing the authentication module.
- Role-based authorization.
- Permission-based access.
- Branch-level authorization.
- Protection against unauthorized record access.

Never:

- Store plain-text passwords.
- Hardcode passwords, API keys or secrets.
- Commit credentials.
- Trust frontend-only permission checks.
- Return sensitive information unnecessarily.

# 8. MULTI-BRANCH BUSINESS RULES

The system supports one company with multiple branches.

Branch-specific transactions must reference the appropriate branch.

Examples:

- Sales
- Purchase
- Stock
- Stock transfers
- Service operations
- Cash and bank operations where applicable

A user may have access to one or multiple branches depending on permissions.

Head Office users may have consolidated access where authorized.

Never assume all users can access all branches.

Validate branch ownership and permissions in the backend.

Centralized customers and company-wide masters should not be duplicated unnecessarily.

Design inter-branch stock transfers as auditable business transactions.

# 9. FINANCIAL AND INVENTORY SAFETY

These modules require additional care.

Financial transactions:
- Use double-entry accounting where applicable.
- Ensure debit and credit consistency.
- Use BigDecimal.
- Prevent duplicate posting.
- Maintain audit history.
- Use database transactions.
- Implement reversal workflows.

Inventory transactions:
- Maintain stock movement history.
- Prevent invalid negative stock according to configured business rules.
- Track vehicle chassis and motor numbers where applicable.
- Prevent duplicate vehicle identifiers.
- Use atomic stock updates.
- Maintain branch-wise inventory.
- Track reservations and stock transfers.

Never implement financial or stock logic using simple direct quantity or balance updates without appropriate transaction records.

# 10. TESTING RULES – MANDATORY

Every module must have automated tests.

Required tests where applicable:

1. Unit tests.
2. Service-layer tests.
3. Repository tests.
4. API integration tests.
5. Request validation tests.
6. Exception handling tests.
7. Security tests.
8. Branch access tests.
9. Transaction rollback tests.
10. Regression tests.

Use JUnit 5 and Mockito.

Use Testcontainers with PostgreSQL for integration tests where appropriate.

Do not rely only on H2 for PostgreSQL-specific integration behavior.

Never:

- Skip tests to make a build pass.
- Delete existing tests to avoid failures.
- Mock every dependency in integration tests.
- Claim tests passed without actually running them.
- Ignore failing tests.

After implementation, run the relevant Maven test commands and report actual results.

# 11. DEVELOPMENT WORKFLOW

Work module by module.

For every new module, follow this sequence:

STEP 1: Understand requirements.

STEP 2: Review existing project architecture.

STEP 3: Identify dependencies on existing modules.

STEP 4: Propose entity and database design.

STEP 5: Propose API endpoints.

STEP 6: Present the implementation plan.

STEP 7: Wait for approval before significant implementation.

STEP 8: Implement the module.

STEP 9: Create Flyway migrations.

STEP 10: Write automated tests.

STEP 11: Run tests and fix failures.

STEP 12: Update documentation.

STEP 13: Summarize completed work.

Do not jump to another module until the current module has been reviewed and approved.

# 12. CHANGE MANAGEMENT

Before modifying existing code:

- Inspect the existing implementation.
- Understand dependencies.
- Identify potential regressions.
- Preserve existing working functionality.
- Explain significant changes.

Do not:

- Rewrite the entire application unnecessarily.
- Delete working code without approval.
- Modify unrelated modules.
- Change database schemas without Flyway migrations.
- Introduce breaking API changes without approval.

Prefer small, focused changes.

# 13. DOCUMENTATION RULES

Maintain documentation in the docs/ directory.

Document:

- Architecture decisions.
- Database relationships.
- API endpoints.
- Business rules.
- Module dependencies.
- Testing procedures.
- Important implementation decisions.

Update README.md when project-level architecture or setup instructions change.

# 14. GIT RULES

Use meaningful Git commits.

Follow Conventional Commit naming:

feat: add customer management
fix: correct stock calculation
test: add CRM service tests
refactor: simplify inventory service
docs: update API documentation
chore: configure Flyway

Never commit secrets, generated credentials, local database files or unnecessary build artifacts.

Do not push, merge or create releases without user approval.

# 15. AI AGENT BEHAVIOUR

Before writing code:

- Read this GEMINI.md.
- Read README.md.
- Inspect the existing repository.
- Check the current project status.
- Understand the requested task.

When requirements are unclear:

- Ask questions.
- Do not invent business rules.
- Present reasonable alternatives.
- Wait for clarification on important architectural decisions.

When implementing:

- Follow existing coding conventions.
- Prefer readable code over clever code.
- Avoid unnecessary abstractions.
- Avoid overengineering.
- Explain important technical decisions.

Never generate the entire ERP in one operation.

Only implement the module or task explicitly requested by the user.

Do not mark a module complete until its implementation and required tests have been verified.

---

# FINAL DEVELOPMENT PRINCIPLE

Business correctness > Code generation speed.

Data integrity > Shortcuts.

Security > Convenience.

Testing > Assumptions.

Maintainability > Unnecessary complexity.

Build this ERP as a professional, reliable business application that can be maintained and extended for years.
