# Car-O-Sell

> A "pragmatic yet experimental" full-stack solution for the Finology engineering challenge.

---

### Haiku

*Steel horse, roaring spice,*
*A chef's precise, clean design,*
*Service is ready.*

---

## 1. Overview

**Car-O-Sell** is a full-stack, monorepo application built in response to the Finology technical assignment. The project's goal is to demonstrate "Code quality," "Thinking process and logic," and "Software Design" over mere completion.

It is engineered to reflect the "experimental yet pragmatic" culture at Finology.

* **Pragmatic:** It uses proven, robust technologies (**Amazon Corretto OpenJDK**, Java Spring Boot, React, PostgreSQL), follows clean architecture principles, and is **developed using Test-Driven Development (TDD)**.
* **Experimental:** It leverages a modern Gradle monorepo structure, a high-speed **Vite** frontend build, an extensible `Factory` design pattern, and is containerized with **Podman**.

The project consists of two main modules, `carosell-api` and `carosell-web`, laid out in a clear monorepo structure:

<details>
<summary>Click to view Directory Structure</summary>

```text
car-o-sell/
├── .editorconfig
├── .gitignore
├── .vscode/
│   ├── extensions.json
│   └── settings.json
├── carosell-api/
│   ├── build.gradle
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/finology/carosell/
│   │   │   │   ├── CarosellApiApplication.java
│   │   │   │   ├── config/
│   │   │   │   │   └── OpenApiConfig.java  (For Springdoc)
│   │   │   │   ├── controller/
│   │   │   │   │   └── CarController.java
│   │   │   │   ├── model/
│   │   │   │   │   ├── Car.java         (Interface)
│   │   │   │   │   ├── ElectricalCar.java
│   │   │   │   │   ├── SportCar.java
│   │   │   │   │   └── TwoWheelerCar.java
│   │   │   │   ├── factory/
│   │   │   │   │   └── CarFactory.java
│   │   │   │   ├── service/
│   │   │   │   │   └── CarService.java
│   │   │   │   └── dto/
│   |   │   │   │       └── CarDTO.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── application-prod.properties
│   │   └── test/
│   │       └── java/com/finology/carosell/
│   │           ├── controller/
│   │           │   └── CarControllerTest.java
│   │           ├── factory/
│   │           │   └── CarFactoryTest.java
│   │           └── service/
│   │               └── CarServiceTest.java
│   └── build/
├── carosell-web/
│   ├── node_modules/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   │   └── CarSelector.tsx
│   │   ├── App.tsx
│   │   ├── App.test.tsx
│   │   └── main.tsx
│   ├── package.json
│   ├── pnpm-lock.yaml
│   ├── tsconfig.json
│   └── vite.config.ts
├── build.gradle
├── gradlew
├── gradlew.bat
├── README.md
└── settings.gradle
```
</details>

## 2. Tech Stack

| Domain | Technology | Rationale |
| :--- | :--- | :--- |
| **Backend** | **Java 17 (Amazon Corretto)**, Spring Boot 3 | The modern, pragmatic standard for enterprise-grade, high-reliability APIs. **Corretto is specified for alignment with Finology's AWS environment.** |
| **Methodology**| **Test-Driven Development (TDD)** | **Directly proves alignment** with Finology's engineering culture. |
| **API Docs** | Springdoc-OpenAPI (Swagger UI) | **"Customer (Developer) Happiness."** Proves an API-first mindset. |
| **Frontend** | React, TypeScript | Provides a robust, type-safe "DIY" development experience for the web UI. |
| **Database** | H2 (Dev) / PostgreSQL (Prod) | H2 for zero-setup local development; PostgreSQL for production-ready persistence. |
| **Backend Build**| Gradle (Monorepo) | Modern, powerful, and expressive build system. Superior to Maven for monorepos. |
| **Frontend Build**| **Vite** / **pnpm** | **Vite** for near-instant HMR and dev server. **pnpm** for efficient package management. |
| **DevOps** | **Podman** | **"Experimental yet Pragmatic."** A daemonless, more secure, rootless alternative to Docker. |

## 3. Design and Engineering Decisions

This section outlines the key technical decisions, rationales, and tradeoffs, as required by the assignment brief.

### 3.1. Development Methodology: Test-Driven Development (TDD)

This project is not just *testable*; it is *test-driven*. All new logic follows the "Red-Green-Refactor" cycle.



* **Red:** Write a failing test for a new feature.
* **Green:** Write the *minimum* amount of code necessary to make the test pass.
* **Refactor:** Clean up the code (e.g., implement the proper design, remove duplication) while ensuring all tests still pass.

* **Choice:** Adhere strictly to TDD for all business logic (services, factories).
* **Rationale:**
    1.  **Direct Cultural Alignment:** This is the core of the "pragmatic collaborator" mindset. It's a direct response to the Finology job description, which values engineers who "believe in engineering best practices (TDD, code reviews) as a tool for team collaboration."
    2.  **Forces Good Design:** TDD forces decoupled, modular code by its very nature. You cannot easily test a monolithic, tightly-coupled service. It naturally leads to patterns like the `CarFactory`.
    3.  **Ultimate "Pragmatism":** It provides a "living documentation" of the system's behavior and creates a safety net that enables fearless refactoring and future extension.

### 3.2. Build System: Gradle Monorepo vs. Maven

* **Choice:** A **Gradle multi-project build** within a single **monorepo**, instead of the more traditional Maven.
* **Rationale:**
    1.  **Pragmatism:** For a full-stack project, a monorepo simplifies dependency management and atomic commits.
    2.  **Modernity:** Gradle is the "experimental yet pragmatic" choice. Its Groovy/Kotlin DSL is more expressive, and its support for multi-project builds, incremental builds, and build caching is vastly superior to Maven's, aligning with Finology's value of "improving development standards."
* **Tradeoff:** Maven, using XML, is often seen as simpler or more rigid for basic projects. However, it becomes cumbersome (via parent POMs and module inheritance) when managing a true full-stack monorepo. Gradle provides a cleaner, more powerful, and scalable foundation for this structure.

### 3.3. API Design: The `CarFactory` Pattern

The core task is to return different `Car` types (`electrical`, `2wheel`, `sport`) with different parts.

* **Challenge:** A simple `if/else` or `switch` statement in the `CarService` is brittle, hard to test, and violates the **Open/Closed Principle**. It's not a "professional" design.
* **Choice:** Implement a **Factory Pattern** (`CarFactory`).
* **Rationale:**
    1.  The `CarService` is decoupled from the concrete implementation of *how* a car is incepted. It simply calls `carFactory.createCar("SPORT")`.
    2.  This "experimental" design is highly extensible. To add a new `HYPERCAR` type, we only need to:
        * Create a `HyperCar` class implementing the `Car` interface.
        * Add it to the `CarFactory`.
    3.  **Zero changes are required in the `CarService` or `CarController`**. This is a robust, clean, and "pragmatic" design that demonstrates a deep understanding of software design principles.



### 3.4. Database & Profiles: H2 vs. PostgreSQL

* **Choice:** Use Spring Boot profiles to support both H2 (embedded) and PostgreSQL.
* **Rationale:**
    * The `default` profile uses **H2**. This is a "Customer Happiness" choice for the developer (or assessor). It allows anyone to clone the repo and run the application *instantly* (`./gradlew :carosell-api:bootRun`) with zero database setup.
    * The `prod` profile uses **PostgreSQL**. This demonstrates readiness for a real-world, production environment.

### 3.5. JDK Choice: Amazon Corretto 17

* **Choice:** Explicitly specify **Amazon Corretto** as the OpenJDK distribution.
* **Rationale:**
    1.  **Direct Production Alignment:** This demonstrates "attention to detail" and "mise en place" by aligning the development environment with Finology's likely production environment (AWS). Corretto is optimized for and supported by AWS.
    2.  **"Customer Happiness" (DevOps):** This small choice simplifies the eventual deployment pipeline, showing a "pragmatic" consideration for the entire software lifecycle, not just local development.

### 3.6. Frontend Build System: Vite vs. Create React App (CRA)

* **Choice:** Use **Vite** as the frontend build tool over the traditional Create React App (CRA).
* **Rationale:**
    1.  **"Experimental" Modernity:** Vite is the modern standard, leveraging native ES modules for a blazing-fast development server and Hot Module Replacement (HMR).
    2.  **"Pragmatic" Developer Happiness:** The near-instant feedback loop from Vite's HMR drastically speeds up development and debugging. This focus on a superior Developer Experience (DX) is a core part of a "pragmatic" engineering culture that values productivity.
* **Tradeoff:** CRA is still widely used and stable. However, it is now considered a legacy tool, and its slow build/reload times are a significant productivity drain. Choosing Vite demonstrates a forward-thinking, "DIY Professional" mindset.

### 3.7. Containerization: Podman vs. Docker

* **Choice:** Use **Podman** (and Podman Desktop) for containerization instead of the traditional Docker daemon.
* **Rationale:**
    1.  **"Experimental" Security & Architecture:** Podman is the daemonless, rootless evolution of container tooling. This aligns with a "DIY Professional" who values security-first principles (rootless by default) and a more robust, modern architecture, avoiding the single-point-of-failure of a privileged daemon. This choice reflects the same deep systems-level thinking demonstrated by the LFCA certification.
    2.  **"Pragmatic" Compatibility:** As an OCI-compliant tool, it's a "pragmatic" drop-in replacement. It can build and run the same `Containerfiles`/`Dockerfiles` and work with the same container images, ensuring full ecosystem compatibility with no loss of function.

## 4. Features & API Endpoints

The API is simple, RESTful, and self-documenting via Springdoc.

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/swagger-ui/index.html` | **Interactive API Documentation (Swagger UI)** |
| `GET` | `/api/v1/cars/types` | Returns a list of all available car types. |
| `GET` | `/api/v1/cars?type=SPORT` | Gets a car of the specified type. |

**Example Response for `?type=SPORT`:**
```json
{
  "type": "SPORT",
  "name": "Firebolt GT",
  "parts": {
    "spoiler": "Carbon Fiber Wing",
    "turbo": "Twin-Scroll"
  }
}
```
The `carosell-web` module provides a simple UI with a dropdown to select a car type and display the formatted JSON response from the API.

## 5. How to Install and Run

### Prerequisites
* **Amazon Corretto 17+ (OpenJDK)** (Download from [Amazon Corretto](https://aws.amazon.com/corretto/))
* Node.js 18+
* **pnpm** (`npm install -g pnpm`)
* (Optional) **Podman** (or any OCI-compliant container runtime)

### 1. Run All Tests (TDD First)
Before running, confirm everything is working as expected.

```bash
# This will run all backend (JUnit) tests
./gradlew :carosell-api:test
```
### 2. Run Backend (API)
From the root `car-o-sell/` directory:

```bash
# Run the Spring Boot application (uses H2 by default)
./gradlew :carosell-api:bootRun
* **API is available at:** `http://localhost:8080/api`
* **Swagger UI is available at:** `http://localhost:8080/api/swagger-ui.html`
```
### 3. Run Frontend (Web)
In a **new terminal**, from the root `car-o-sell/` directory:

```bash
# Navigate to the web module
cd carosell-web
```
## Install dependencies
```
pnpm install
```

## Run the React dev server (powered by Vite)
```
pnpm dev
```
The frontend will be available at `http://localhost:3000`.
