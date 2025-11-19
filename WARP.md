# WARP.md

This file provides guidance to WARP (warp.dev) when working with code in this repository.

## Project Overview

This is a minimal Spring Boot 3.2.0 web application using Java 17. The project demonstrates basic Spring MVC with Thymeleaf templating.

**Technology Stack:**
- Spring Boot 3.2.0 (Spring Web, Thymeleaf, DevTools)
- Java 17
- Maven for dependency management
- NetBeans IDE configuration

## Architecture

**Entry Point:**
- `SpringMininal.java` - Main Spring Boot application class with `@SpringBootApplication` annotation

**Controllers:**
- `HelloController.java` - Single `@Controller` that handles the root path ("/") and renders Thymeleaf templates

**Views:**
- `src/main/resources/templates/` - Thymeleaf HTML templates
- Templates use Thymeleaf namespace (`xmlns:th="http://www.thymeleaf.org"`)

**Package Structure:**
```
com.mycompany.springmininal
├── SpringMininal.java (Application entry point)
└── HelloController.java (Web controllers)
```

## Common Commands

### Building and Running

**Run the application:**
```powershell
mvn spring-boot:run
```

**Build the project:**
```powershell
mvn clean install
```

**Compile only:**
```powershell
mvn compile
```

**Package as JAR:**
```powershell
mvn package
```

**Run packaged JAR:**
```powershell
java -jar target\SpringMininal-1.0-SNAPSHOT.jar
```

### Development

**Clean build artifacts:**
```powershell
mvn clean
```

**Verify dependencies:**
```powershell
mvn dependency:tree
```

**Spring Boot DevTools** is enabled, providing automatic restart when classes are recompiled.

### NetBeans IDE

This project includes NetBeans-specific configuration:
- `nbactions.xml` defines run, debug, and profile actions
- Main class: `com.mycompany.springmininal.SpringMininal`
- Compile-on-save is enabled

## Development Guidelines

### Adding New Controllers

1. Create controller class in `com.mycompany.springmininal` package
2. Annotate with `@Controller` for view rendering or `@RestController` for REST APIs
3. Use `@GetMapping`, `@PostMapping`, etc. for request mappings
4. For Thymeleaf views, return template name as String

### Adding New Thymeleaf Templates

1. Create `.html` files in `src/main/resources/templates/`
2. Include Thymeleaf namespace: `xmlns:th="http://www.thymeleaf.org"`
3. Use `th:text`, `th:attr`, etc. for dynamic content
4. Controllers return template name (without `.html` extension)

### Spring Boot Configuration

- Configuration files would go in `src/main/resources/` as `application.properties` or `application.yml`
- Default server port is 8080 unless overridden

### Testing

- No test framework is currently configured in `pom.xml`
- To add testing, include `spring-boot-starter-test` dependency and create tests in `src/test/java/`

## Project Patterns

- **No REST endpoints**: Current implementation uses traditional MVC with server-side rendering
- **Thymeleaf for views**: All HTML responses are rendered via Thymeleaf templates
- **Model-View-Controller**: Controllers populate `Model` objects and return view names
- **Spring Boot conventions**: Application uses Spring Boot auto-configuration and starter dependencies
