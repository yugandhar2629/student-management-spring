# Student Management System — Spring Framework (Without Spring Boot)

## Requirements
- JDK 11
- Eclipse IDE (with Maven integration) or another Java IDE
- Internet connection for Maven to download Spring dependencies

## Import into Eclipse
1. Extract this ZIP file.
2. Open Eclipse.
3. Select **File → Import → Maven → Existing Maven Projects**.
4. Browse to the extracted `StudentManagementSpring` folder.
5. Select the project and click **Finish**.
6. If dependencies do not appear, right-click the project → **Maven → Update Project**.
7. Open `src/main/java/com/training/student/Main.java`.
8. Right-click → **Run As → Java Application**.

## Design
- `Student`: model class.
- `StudentRepository`: repository interface.
- `InMemoryStudentRepository`: ArrayList-based implementation.
- `StudentService`: validation and business operations.
- `AppConfig`: Spring Java configuration using `@Configuration` and `@Bean`.
- `Main`: starts the Spring container and calls the service.

This is a plain Maven Java project. It does not use Spring Boot, a database, or REST APIs.
