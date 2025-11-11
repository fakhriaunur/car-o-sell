# 🚗 Car-o-Sell: A Full-Stack TDD Project

This project is a complete full-stack application built from the ground up using a professional, Test-Driven Development (TDD) workflow. It features a Java Spring Boot backend and a React (TypeScript) frontend, all managed within a Gradle monorepo.

This entire application was built iteratively, with each feature first being proven by a failing ("Red") test, then implemented to pass ("Green"), and finally cleaned up ("Refactor").

## Core Concepts Demonstrated

* **Test-Driven Development (TDD):** A strict Red-Green-Refactor workflow was applied at every layer.
* **Gradle Monorepo:** A multi-project build separates the `carosell-api` (backend) and `carosell-web` (frontend).
* **Spring Boot Backend:** A robust API built with `spring-boot-starter-web`, `data-jpa`, and `h2` (in-memory).
* **React + Vite + TypeScript Frontend:** A modern, type-safe frontend built with `pnpm`.
* **API Design:** A clean RESTful API with request DTOs (`CreateCarRequest`) and "Read"/"Create" operations.
* **Architectural Pattern:** Deliberate separation of "Specification" (DTOs) from "Entity" (Persistence Model).
* **CORS Configuration:** A `WebConfig` file on the backend to securely enable a decoupled frontend.
* **Gradle + PNPM Integration:** The root `carosell-web/build.gradle` is configured to run `pnpm` tasks.

## Design Rationale & TDD Workflow

The primary goal was to build the application following a strict TDD methodology. This means **no production code was written without a failing test first.**

### 1. Architectural Choice: Monorepo

A Gradle monorepo was chosen to keep both backend and frontend code in a single repository, while maintaining them as separate, independent projects (`carosell-api` and `carosell-web`). This simplifies dependency management and ensures a single source of truth.

### 2. Backend TDD (Inside-Out)

The backend was built using an "inside-out" approach, starting with the core business logic and moving outward to the API layer.

#### TDD #1: The Factory (Validation & "Experimental" Design)

* **Goal:** Prove the "experimental" (flexible) part of the `README`. Create a factory that builds different types of cars.
* **Design Decision:** We separated the *public contract* from the *implementation*.
    * **`CarSpec.java` (Interface):** This is our "blueprint" or API contract. It defines *what* a car is for the rest of the app, but not *how* it's made.
    * **`CarFactory.java`:** A class whose sole job is to take a `CarType` (enum) and produce a concrete implementation (`SportCar`, `ElectricalCar`, etc.) that fulfills the `CarSpec` contract.
* **TDD Log:**
    * **RED:** Wrote `CarFactoryTest` expecting `IllegalArgumentException` when `createCar(null)` was called. The test failed because the method didn't exist/didn't validate.
    * **GREEN:** Implemented the `if (type == null)` check in `CarFactory.java` to make the test pass.
    * **REFACTOR:** Added tests for all valid `CarType` enums to ensure each one returned a non-null, correct instance.

#### TDD #2: The Service (Persistence & "Translation" Logic)

* **Goal:** Create a service that can save a car to the database.
* **Design Decision:** We introduced a second "Car" object, this one for *persistence*.
    * **`Car.java` (POJO/Entity):** This `@Entity` class is our "steel." It's what's *actually* saved to the database. It is separate from the `CarSpec` interface.
    * **`CarRepository.java`:** A standard `JpaRepository` interface.
    * **`CarService.java`:** The "Head Chef." Its job is to **translate** the "blueprint" (`CarSpec`) from the factory into the "steel" (`Car` entity) that the repository can save.
* **TDD Log (Create):**
    * **RED:** Wrote `CarServiceTest` for `createCar()`. We mocked the `CarFactory` and `CarRepository`. The test failed with a `NullPointerException` because our "dumb stub" `CarService` returned `null`.
    * **GREEN:** Implemented the `createCar()` logic: 1) call factory, 2) call `translateSpecToEntity()`, 3) call `repository.save()`. The test passed.
* **TDD Log (Read):**
    * This process was repeated for `findCars()`, `findCarById()`, and `findCars(type)`. Each time, a "Red" test was added to `CarServiceTest`, the service was updated, and the test went "Green".

#### TDD #3: The Controller (API Layer)

* **Goal:** Expose the service logic as a RESTful API.
* **Design Decision:** A standard `CarController.java` using `@RestController`. We introduced a `CreateCarRequest.java` DTO for the request body.
* **TDD Log (Create):**
    * **RED:** Wrote `CarControllerTest` using `@WebMvcTest` and `@MockitoBean`. We used `MockMvc` to simulate a `POST /api/v1/cars` request. The test failed with a **404 Not Found** because the endpoint didn't exist.
    * **GREEN:** Added the `@PostMapping` method to `CarController.java`. The test passed, returning a **201 Created**.
* **TDD Log (Read):**
    * This was repeated for `GET /api/v1/cars`, `GET /api/v1/cars?type=...`, and `GET /api/v1/cars/{id}`. Each test failed (404) and was then implemented to pass (200 OK).

### 3. Frontend Development

* **Technology:** React + Vite + TypeScript + `pnpm`.
* **Type Safety:** We created `Car` and `CarType` interfaces in `App.tsx` that *exactly match* the JSON responses from our Spring Boot backend, providing end-to-end type safety.
* **CORS Fix:** The `carosell-api` backend includes `WebConfig.java` to add CORS headers (`Access-Control-Allow-Origin: *`). This was necessary because the frontend (e.g., `localhost:5173`) and backend (`localhost:8080`) run on different ports.
* **Gradle Integration:** The `carosell-web/build.gradle` file is configured with custom `Exec` tasks to run `pnpm install`, `pnpm run build`, and `pnpm run dev`.

## Project Structure

```
car-o-sell/
├── .gradle/
├── carosell-api/
│   ├── build.gradle              # Backend dependencies (Spring Boot)
│   └── src/
│       ├── main/java/...         # Spring Boot application code
│       │   ├── config/           # (WebConfig.java)
│       │   ├── controller/       # (CarController.java)
│       │   ├── dto/              # (CreateCarRequest.java)  <-- UPDATED
│       │   ├── factory/          # (CarFactory.java)
│       │   ├── model/            # (Car.java, CarSpec.java, CarType.java) <-- UPDATED
│       │   ├── repository/       # (CarRepository.java)
│       │   └── service/          # (CarService.java)
│       └── test/java/...         # All TDD test suites
├── carosell-web/
│   ├── build.gradle              # Frontend build (PNPM integration)
│   ├── package.json              # Frontend dependencies
│   ├── pnpm-lock.yaml
│   ├── vite.config.js
│   ├── tsconfig.json
│   └── src/
│       ├── App.tsx               # Main React component
│       ├── main.tsx              # React entry point
│       └── index.css             # Styles
├── build.gradle                  # Root Gradle monorepo config
└── settings.gradle               # Root monorepo settings
```

## How to Run

This application requires **two separate terminals** to run the backend and frontend servers simultaneously.

**Prerequisites:**
* Java (JDK 17+)
* Gradle (v8.x+)
* Node.js (v18+)
* `pnpm` (e.g., `npm install -g pnpm`)

### Terminal 1: Run the Backend (Spring Boot API)

1.  Open a terminal in the project's root (`car-o-sell/`).
2.  Run the `bootRun` task for the `carosell-api` project:

    ```bash
    ./gradlew :carosell-api:bootRun
    ```

3.  The backend is now running. You can view:
    * **API Docs:** `http://localhost:8080/api/swagger-ui.html`
    * **Database:** `http://localhost:8080/api/h2-console`
        (JDBC URL: `jdbc:h2:mem:testdb`, User: `sa`, Pass: `password`)

### Terminal 2: Run the Frontend (React + Vite)

1.  Open a **second terminal** in the project's root (`car-o-sell/`).
2.  Run the `pnpmDev` task for the `carosell-web` project:

    ```bash
    ./gradlew :carosell-web:pnpmDev
    ```

3.  The frontend is now running.
    * **Open the App:** `http://localhost:5173/`

Your React app will load and successfully fetch data from the `localhost:8080` API.

## How to Test

To run all backend TDD test suites and build the entire monorepo:

```bash
# From the root (car-o-sell/) directory
./gradlew build
```

This single command will:
1.  Run all Java tests in `carosell-api`.
2.  Build the Spring Boot `.jar` file.
3.  Run `pnpm install` and `pnpm run build` in `carosell-web`.

## API Endpoints

* `POST /api/v1/cars`
    * Creates a new car.
    * Body: `{ "type": "SPORT" }`
* `GET /api/v1/cars`
    * Returns a list of all cars.
* `GET /api/v1/cars?type={type}`
    * Returns a filtered list of cars (e.g., `?type=SPORT`).
* `GET /api/v1/cars/{id}`
    * Returns a single car by its ID.
