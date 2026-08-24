# Spotify Rest Assured API Automation Framework

A scalable and maintainable REST API Automation Framework built using **Java**, **Rest Assured**, **Cucumber BDD**, **TestNG**, and **Maven** following industry-standard automation practices.

---

## Project Overview

This framework automates Spotify Playlist APIs and demonstrates a layered automation architecture with reusable components, centralized request specifications, automatic OAuth token management, and Cucumber BDD implementation.

Currently implemented APIs:

- Create Playlist
- Get Playlist

Upcoming:

- Update Playlist
- Delete Playlist
- GitHub Actions CI
- Jenkins Integration
- Allure Reports
- Docker Support

---

## Tech Stack

- Java 11
- Rest Assured
- Maven
- Cucumber BDD
- TestNG
- Jackson
- Git
- GitHub

---

## Framework Highlights

- Layered Architecture
- Reusable API Methods
- Base API Class
- Centralized Request Specification
- Automatic OAuth Token Refresh
- External Configuration
- POJO Serialization
- Scenario Context
- Maven Build Support
- Easy CI/CD Integration

---

## Project Structure

```
Spotify_RestAssured_Framework
│
├── src/main/java
│   ├── api
│   ├── auth
│   ├── base
│   ├── constants
│   ├── pojo
│   ├── specifications
│   └── utils
│
├── src/test/java
│   ├── runner
│   ├── steps
│   └── context
│
├── src/test/resources
│   ├── Spotifyfeatures
│   └── config.properties
│
├── pom.xml
└── testng.xml
```

---

## Features

✔ OAuth Token Generation

✔ Automatic Token Refresh

✔ Request Specification Builder

✔ Response Validation

✔ Scenario Context

✔ Cucumber BDD

✔ TestNG Runner

✔ Externalized Configuration

✔ POJO Request Models

---

## Running the Tests

Execute all tests:

```bash
mvn clean test
```

Run regression suite:

```bash
mvn test -Dcucumber.filter.tags="@Regression"
```

---

## Current API Coverage

| API | Status |
|------|--------|
| Create Playlist | ✅ |
| Get Playlist | ✅ |
| Update Playlist | ⏳ |
| Delete Playlist | ⏳ |

---

## Future Enhancements

- Jenkins Integration
- GitHub Actions CI/CD
- Docker
- Allure Reports
- Extent Reports
- Log4j2 Logging
- Retry Analyzer
- Data Driven Testing

---

## Author

**Akash Choubey**

Automation Test Engineer
