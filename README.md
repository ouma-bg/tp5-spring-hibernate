# Spring & Hibernate Integration

Academic lab: Spring dependency injection and Hibernate persistence for student records.

## What this project demonstrates

StudentDao, StudentService and AppConfig demonstrate the separation of persistence, business logic and configuration. H2 and MySQL profiles are provided.

## Technology

- Java 17 and Maven
- `spring-context`
- `spring-orm`
- `hibernate-core`
- `mysql-connector-j`
- `h2`
- `slf4j-simple`

## Repository layout

| Path | Purpose |
| --- | --- |
| [tp5-spring-hibernate-main/pom.xml](tp5-spring-hibernate-main/pom.xml) | Build and dependency definitions |
| [tp5-spring-hibernate-main/src/main/java/](tp5-spring-hibernate-main/src/main/java/) | Application source |
| [tp5-spring-hibernate-main/src/main/resources/database-h2.properties](tp5-spring-hibernate-main/src/main/resources/database-h2.properties) | Runtime configuration |
| [tp5-spring-hibernate-main/src/main/resources/database-mysql.properties](tp5-spring-hibernate-main/src/main/resources/database-mysql.properties) | Runtime configuration |

## Local setup

Install a compatible JDK and Maven. Start any database or identity provider described above, then configure the connection locally. Spring Boot datasource values can be overridden with SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME and SPRING_DATASOURCE_PASSWORD.

Commands below start at the repository root:

```bash
cd tp5-spring-hibernate-main
mvn clean package -DskipTests
mvn compile exec:java -Ddb.profile=h2
```

## Verification

Run `mvn test` from `tp5-spring-hibernate-main`. This invokes the existing Maven test lifecycle; it does not imply that an automated test suite exists. Database-backed integration tests require their configured services. For Spring Boot modules, open http://localhost:8080 after startup and exercise the routes described above.

## Configuration and security

This is an academic learning project. Demonstration accounts, permissive local settings and sample secrets are unsuitable for public deployment. Keep credentials in environment variables or untracked local configuration, and review the dependency versions before deployment. Existing generated files remain tracked until a separate cleanup is approved.

## Module documentation

The [original module guide](tp5-spring-hibernate-main/README.md) contains additional endpoints and configuration examples. Run its commands from the module directory shown above.
