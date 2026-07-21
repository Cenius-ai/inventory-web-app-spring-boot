# Installation Guide

## 1. Prerequisites

- **Java Development Kit (JDK) 21** – ensure `java` and `javac` are on your `PATH`.
- **Maven** (optional) – the project includes the Maven wrapper (`mvnw`), which downloads the required Maven version automatically.

## 2. Get the Code

Obtain the project source code and navigate to its root directory (the directory containing `pom.xml`).

## 3. Install Dependencies

Run the following command to download all dependencies and compile the project (tests are skipped to speed up the process):

```
./mvnw install -DskipTests
```

## 4. Environment Variables

No environment variables need to be set.

## 5. Database

The application uses an embedded H2 in‑memory database. No external database setup or configuration is required – the database is created automatically when the application starts and is destroyed when it stops.

## 6. Running the Application

Start the application in development mode:

```
./mvnw spring-boot:run
```

The application will be available at `http://0.0.0.0:8080`.

## 7. Running Tests

Execute the test suite with:

```
./mvnw test
```

## 8. Building for Production

Create a standalone JAR file:

```
./mvnw package
```

The resulting JAR will be placed in the `target/` directory. Run it with:

```
java -jar target/inventory-0.1.0.jar
```

## 9. Troubleshooting

- **Maven wrapper permission denied**  
  If you get a "permission denied" error when running `./mvnw`, make it executable:
  ```
  chmod +x mvnw
  ```
- **Port already in use**  
  If port `8080` is occupied, stop the other process or change the server port in `src/main/resources/application.properties` by adding `server.port=<new-port>`.
- **JDK not found**  
  Ensure `java -version` reports version 21.x. If not, install JDK 21 and update your `PATH`.