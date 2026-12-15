# Academy JDBC Management

Runnable console CRUD project using your existing MySQL `academy_db` database.

## Requirements
- JDK 17+ (JDK 21 is fine)
- MySQL Server running on localhost port 3306
- Maven 3.8+ (downloads Connector/J automatically)
- Existing `academy_db` database with `students` and `courses` tables

## Expected schema
`students(student_id, full_name, email, age, course)`
`courses(course_id, course_name, fee)`

The project does not recreate, truncate, or delete your tables.

## Configure credentials
Edit `src/main/resources/db.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/academy_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.username=root
db.password=root123
```
Change the password if yours differs. `root123` is a weak classroom-only password; use a strong password and never expose this configuration publicly.

## Run
Open a terminal in the folder containing `pom.xml`:
```bash
mvn clean compile
mvn exec:java
```
Internet is required on first run so Maven can download the MySQL JDBC driver and plugins.

## Menu
1 Display students (SELECT / ResultSet)
2 Add student (INSERT)
3 Update student's course (UPDATE)
4 Delete student (DELETE)
5 Display courses
6 Add course
7 Update course fee
8 Delete course
0 Exit

Use new primary keys and unique email addresses when inserting. Existing sample IDs/emails may already be in use.

## Open in VS Code
Install the Extension Pack for Java, open this folder, allow Maven import, then run `Main.java` or use the terminal commands above.

## Concepts demonstrated
JDBC connection, DriverManager, Connection, PreparedStatement, ResultSet, executeQuery, executeUpdate, parameter placeholders, try-with-resources, DAO separation and exception handling.
