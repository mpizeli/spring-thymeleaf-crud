# Spring Boot Thymeleaf CRUD Application

A simple CRUD (Create, Read, Update, Delete) web application built with Spring Boot and Thymeleaf, demonstrating basic person management functionality.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [API Endpoints](#api-endpoints)
- [Development](#development)

## ✨ Features

- **List View**: Display all persons in a responsive table
- **Create**: Add new persons with full details
- **Read**: View detailed information for individual persons
- **Update**: Edit existing person records
- **Delete**: Remove persons with confirmation modal
- **Bootstrap UI**: Modern, responsive interface with Font Awesome icons
- **In-Memory Storage**: Person data stored in-memory (data resets on restart)

## 🛠 Technology Stack

- **Java 21**
- **Spring Boot 3.2.0**
  - Spring Web
  - Spring Boot DevTools
  - Thymeleaf Template Engine
- **Bootstrap 5.3.0** (for styling)
- **Font Awesome 6.4.0** (for icons)
- **Maven** (build tool)

## 📁 Project Structure

```
spring-thymeleaf-crud/
├── src/
│   ├── main/
│   │   ├── java/gov/ypaat/springthymeleafcrud/
│   │   │   ├── SpringMininal.java           # Main application entry point
│   │   │   ├── controller/
│   │   │   │   └── PersonController.java    # Handles web requests
│   │   │   ├── model/
│   │   │   │   └── Person.java              # Person domain model
│   │   │   └── service/
│   │   │       └── PersonService.java       # Business logic layer
│   │   └── resources/
│   │       └── templates/                   # Thymeleaf HTML templates
│   │           ├── index.html               # Home page
│   │           └── person/
│   │               ├── person_list.html     # List all persons
│   │               ├── person_detail.html   # View person details
│   │               ├── person_create.html   # Create new person
│   │               └── person_edit.html     # Edit person
│   └── test/
│       └── java/                            # Test files
├── pom.xml                                  # Maven configuration
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+

### Installation

1. **Clone the repository** (or download the source code):
   ```powershell
   git clone <repository-url>
   cd SpringThymeleafCrud
   ```

2. **Build the project**:
   ```powershell
   mvn clean install
   ```

3. **Run the application**:
   ```powershell
   mvn spring-boot:run
   ```

4. **Access the application**:
   Open your browser and navigate to `http://localhost:8080`

## 💻 Usage

### Home Page

Navigate to `http://localhost:8080` to see the welcome page with links to available features.

### Person Management

- **View All Persons**: `http://localhost:8080/persons`
- **Create New Person**: Click "Create New Person" button on the list page
- **View Details**: Click "View" button next to any person
- **Edit Person**: Click "Edit" button next to any person
- **Delete Person**: Click "Delete" button and confirm in the modal

### Sample Data

The application comes pre-loaded with 4 sample persons:
- John Doe
- Jane Smith
- Bob Johnson
- Alice Williams

## 🔌 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Home page |
| GET | `/persons` | List all persons |
| GET | `/persons/{id}` | View person details |
| GET | `/persons/new` | Display create form |
| POST | `/persons/new` | Create new person |
| GET | `/persons/{id}/edit` | Display edit form |
| POST | `/persons/{id}` | Update person |
| POST | `/persons/{id}/delete` | Delete person |

## 🔧 Development

### Running in Development Mode

Spring Boot DevTools is included, which provides automatic restart when classes are recompiled:

```powershell
mvn spring-boot:run
```

### Building for Production

Package the application as a JAR:

```powershell
mvn package
```

Run the packaged JAR:

```powershell
java -jar target\SpringMininal-1.0-SNAPSHOT.jar
```

### Project Configuration

- **Port**: Default is `8080` (can be changed in `application.properties`)
- **Package**: `gov.ypaat.springthymeleafcrud`
- **Main Class**: `gov.ypaat.springthymeleafcrud.SpringMininal`

### Testing

The project includes test stubs in `src/test/java/`. Run tests with:

```powershell
mvn test
```

### Clean Build Artifacts

```powershell
mvn clean
```

## 📝 Notes

- **Data Persistence**: Currently uses in-memory storage. Data is lost when the application restarts. To persist data, integrate a database (H2, PostgreSQL, MySQL, etc.) and use Spring Data JPA.
- **Validation**: No input validation is implemented. Consider adding Spring Validation annotations for production use.
- **Security**: No authentication/authorization is implemented. Add Spring Security for production deployments.

## 📄 License

This is a tutorial/learning project. Feel free to use and modify as needed.

## 👤 Author

nekta

---

For more development guidance and AI assistant instructions, see [WARP.md](WARP.md).
