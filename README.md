# Java ML Risk Scoring Engine

Large Java backend project for transaction risk scoring with model-friendly feature extraction and decision APIs.

## Why this project is strong

- Real backend design with scoring workflow and explainability output
- Feature engineering module separated from API layer
- Rule + score hybrid decisioning pattern (common in fintech systems)
- Automated tests, Docker, and CI

## Tech Stack

- Java 21
- Spring Boot 3
- Maven
- JUnit 5 / MockMvc
- Docker
- GitHub Actions

## API

- `POST /api/risk/score` - score a transaction
- `POST /api/risk/batch` - score list of transactions
- `GET /api/risk/health` - health endpoint

## Run

```bash
mvn spring-boot:run
```

## Test

```bash
mvn test
```
