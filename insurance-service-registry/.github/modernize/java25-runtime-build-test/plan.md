# Modernization Plan: Java 25 Runtime and Build/Test Compatibility

**Project**: insurance-service-registry

## Technical Framework

- **Language**: Java 17 (Maven target); project IDE setting currently names JDK 23
- **Framework**: Spring Boot 4.1.2; Spring Cloud 2025.1.4
- **Build Tool**: Maven Wrapper 3.10.0
- **Application**: Spring Cloud Netflix Eureka Server

## Overview

Upgrade this application from Java 17 to Java 25 while preserving its existing
service-registry behavior. Align the build, test, and directly relevant
project-level development configuration and documentation with Java 25. Keep the
existing application framework, dependencies, service configuration, and
observable behavior unchanged unless a compatibility adjustment is necessary
for Java 25.

## Migration Impact Summary

| Area | Current | Target |
|---|---|---|
| Java runtime/build target | Java 17 | Java 25 |
| Frameworks | Boot 4.1.2 / Cloud 2025.1.4 | No version change |
| Build and tests | Maven Wrapper / current tests | Java 25 compatible |
| Service behavior | Eureka registry on port 8761 | Preserved |

## Assessment Evidence

The completed AppCAT report (`report-20261106122146`) reports JDK 17 and
identifies **"Java Version is not the latest LTS"**
(`azure-java-version-02000`) at `pom.xml:30`. The finding is confirmed by the
current `<java.version>17</java.version>` property. The existing Spring Boot
parent is 4.1.2, which the Java upgrade guideline lists as compatible with
Java 25. Other assessment findings concern cloud readiness or framework
changes and are outside this plan's scope.

## Scope and Constraints

- Make Java 25 the project's target runtime and build/test Java level.
- Align directly relevant project configuration, including the project-level
  IDE Java setting where maintained, and document the Java 25 prerequisite and
  applicable build/test usage in project guidance.
- Retain existing Spring Boot, Spring Cloud, Eureka settings, dependency
  versions, and service behavior; make no unrelated dependency or API changes.
- Preserve the Eureka service name, standalone registry settings, and port.
- Do not add a separate integration-test suite; validate the existing test
  suite under Java 25.
- Do not modify Docker/container, Azure deployment/cloud-readiness, or
  infrastructure configuration.
- The separate `insurance-policies` project is explicitly out of scope unless
  direct ownership or a direct reference is established.
- Implement the plan without intermediate approval pauses.

## Validation Goals

- Build successfully with Java 25 through the Maven Wrapper.
- Run all existing tests on Java 25, including the Spring application context
  test.
- Confirm the Eureka application starts with its existing service name and
  registry configuration and that the configured port remains unchanged.
- Review changed documentation/configuration for Java 25 consistency and
  verify that no out-of-scope cloud/deployment or separate-project changes are
  introduced.
