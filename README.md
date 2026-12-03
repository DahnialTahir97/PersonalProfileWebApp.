# MySpace – Profile Management System

CSC584 Enterprise Programming assignment: Java Servlet, JSP, JavaBean and PostgreSQL JDBC.

## Features
- Create and save student profiles to PostgreSQL.
- JavaBean model: `ProfileBean.java`.
- JDBC data access using prepared statements.
- View all saved profiles.
- Search profiles by student name or Student ID.
- Delete a profile.
- Responsive HTML/CSS interface.

## Technologies
- Java 8, Servlet 3.1 and JSP
- PostgreSQL (Neon)
- JDBC / PostgreSQL JDBC driver
- NetBeans 8.2 and GlassFish 4.1.1 for local Ant project execution
- Maven and Docker for Render deployment

## Database setup (Neon)
1. Create a Neon PostgreSQL database named `student_profiles`.
2. Run the SQL in `database/schema.sql` inside that database.
3. Set the Neon connection string as Render environment variable `DATABASE_URL`.
4. Never commit database credentials to GitHub.

See [database setup](database/README.md).

## Run locally in NetBeans
1. Open the existing NetBeans project.
2. Download PostgreSQL JDBC 42.7.x from https://jdbc.postgresql.org/download/.
3. Put the JAR in `web/WEB-INF/lib` (or add it to the project libraries).
4. Set `DATABASE_URL` in the environment used by NetBeans/GlassFish.
5. Clean and Build, then Run on GlassFish.

## Deploy to Render
The root `Dockerfile` builds the WAR using Maven and runs it on Tomcat 9. Configure `DATABASE_URL` in the Render service. The Render web service must use this repository's `main` branch.

## Project structure
- `src/java/com/personalprofile/bean/ProfileBean.java` – JavaBean
- `src/java/com/personalprofile/dao/ProfileDAO.java` – JDBC queries
- `src/java/com/personalprofile/util/DBUtil.java` – database connection
- `src/java/com/personalprofile/servlet/ProfileServlet.java` – form, list, search and delete controller
- `web/index.html` – profile form
- `web/profile.jsp` – saved profile result
- `web/viewProfiles.jsp` – profile list and search
- `database/schema.sql` – PostgreSQL table schema
- `pom.xml` and `Dockerfile` – cloud build and deployment

No database credentials are stored in this repository.
