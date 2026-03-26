# Student Course Registration System

A Java-based application for managing student course registrations using Maven.

## Features

- Student model with attributes like name, marks, etc.
- Service class for handling student operations
- Custom exception for invalid marks

## Prerequisites

- Java 8 or higher
- Maven 3.x

## Building the Project

1. Clone the repository
2. Navigate to the project directory
3. Run the following command to build:

```bash
mvn clean compile
```

## Running the Application

To run the main application:

```bash
mvn exec:java -Dexec.mainClass="com.student.app.App"
```

## Project Structure

- `src/main/java/com/student/app/App.java` - Main application class
- `src/main/java/com/student/model/Student.java` - Student model class
- `src/main/java/com/student/service/StudentService.java` - Service class for student operations
- `src/main/java/com/student/exception/InvalidMarksException.java` - Custom exception for invalid marks
- `pom.xml` - Maven configuration file

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.