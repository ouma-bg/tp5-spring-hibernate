# TP5 - Spring and Hibernate Integration

Simple Maven project for integrating Spring Core with Hibernate ORM.

## Technologies

- Java 17
- Maven
- Spring Core / IoC / DI
- Spring ORM
- Hibernate ORM
- MySQL
- H2 for quick local testing

## Project Structure

```text
src/main/java/com/example/tp5
  config/AppConfig.java
  dao/StudentDao.java
  entity/Student.java
  service/StudentService.java
  MainApp.java
src/main/resources
  database-mysql.properties
  database-h2.properties
sql/create_database.sql
```

## MySQL Setup

Run the SQL file:

```sql
CREATE DATABASE IF NOT EXISTS tp5_spring_hibernate;
```

Or use:

```text
sql/create_database.sql
```

Then update `src/main/resources/database-mysql.properties` if your MySQL username or password is different.

## Run with MySQL

```powershell
.\mvnw.cmd compile exec:java
```

## Run with H2

```powershell
.\mvnw.cmd compile exec:java '-Ddb.profile=h2'
```

## Eclipse

1. Open Eclipse.
2. Choose `File > Import > Existing Maven Projects`.
3. Select this project folder.
4. Let Eclipse download Maven dependencies.
5. Run `com.example.tp5.MainApp` as a Java application.
6. For H2, add this VM argument: `-Ddb.profile=h2`.
