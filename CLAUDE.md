# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project overview

`bank-backend` ("Yapay Zekâ Bank Projesi") is an early-stage Spring Boot backend, currently just past the
Spring Initializr scaffold stage. The only planned domain model documented so far (see `PROJECT_PLAN.md`) is
an `Account` entity with CRUD operations:

- id
- email
- password
- username
- firstName
- lastName
- phoneNumber

There is no existing package structure beyond `com.mimaraslan` (containing only the application entry point),
no persistence layer, and no REST controllers yet — expect to be creating these from scratch. When adding the
`Account` feature, follow standard Spring Boot layering (controller / service / repository / entity) under
`src/main/java/com/mimaraslan/...` since no precedent exists in-repo to follow instead.

## Tech stack

- Java 17 (toolchain-pinned in `build.gradle`)
- Spring Boot 4.1.0, managed via `io.spring.dependency-management` 1.1.7
- Gradle (wrapper committed; use `gradlew`/`gradlew.bat`, not a system-installed Gradle)
- Current dependencies: `spring-boot-starter-actuator`, `spring-boot-starter-webmvc` (+ test variants of both),
  `spring-boot-devtools` (development only), JUnit 5 via `junit-platform-launcher`
- No database/persistence dependency has been added yet — adding the `Account` CRUD model will require choosing
  and adding a data layer (e.g. Spring Data JPA + a driver) since none is currently declared

## Commands

This is a Windows environment; use `gradlew.bat` (PowerShell) or `./gradlew` (Bash) equivalently.

```
gradlew.bat build              # full build (compiles + runs tests)
gradlew.bat bootRun            # run the application locally
gradlew.bat test               # run all tests (JUnit 5 / JUnit Platform)
gradlew.bat test --tests "com.mimaraslan.BankBackendApplicationTests"   # run a single test class
gradlew.bat test --tests "com.mimaraslan.BankBackendApplicationTests.contextLoads"   # run a single test method
```

There is no linter or formatter configured in this project.

## Notes

- Not currently a git repository — there is no `.git` directory, so git-based history/diff tooling won't work
  until one is initialized.
- `spring.application.name=bank-backend` is the only configured property (`src/main/resources/application.properties`).
  Server port, datasource, and other config are all unset defaults.