# MySpace — Profile Management System

A student profile management web application developed for **CSC584: Enterprise Programming**. This project extends the original Assignment 1 profile form into a database-driven system using Java Servlet, JSP, JavaBean and PostgreSQL.

**Create · View · Search · Delete · Upload profile photos**

## Overview

MySpace allows users to submit student profile information, optionally upload a profile photo, save it in PostgreSQL, view saved records, search by name or Student ID, and delete records.

The application follows a traditional Java web architecture:
- **JavaBean** represents profile data.
- **Servlet** processes form submissions and serves profile photos.
- **JDBC / DAO** communicates with PostgreSQL.
- **JSP** displays saved profile details and profile listings.

## Features

| Feature | Description |
|---|---|
| Create profile | Submit a profile form and save details to PostgreSQL. |
| Upload profile photo | Optional JPG, PNG or WebP image upload, maximum 2 MB. |
| View submitted profile | Display the submitted profile and uploaded photo. |
| View all profiles | Retrieve and display profile records from the database. |
| Search profiles | Search using a student's name or Student ID. |
| Delete profile | Remove a selected profile from the database. |
| Responsive interface | Layout adapts to desktop and mobile screens. |

## Technology stack

- **Language:** Java 8
- **Web:** Java Servlet 3.1, JSP, HTML and CSS
- **Database:** PostgreSQL
- **Database access:** JDBC and PostgreSQL JDBC Driver
- **IDE / local environment:** NetBeans 8.2 and GlassFish 4.1.1
- **Cloud deployment:** Docker, Maven and Render
- **Database hosting:** Neon

## Assignment requirements

| Assignment requirement | Implementation |
|---|---|
| Create `student_profiles` database and `profiles` table | `database/schema.sql` |
| Develop `ProfileBean.java` with private attributes, getters and setters | `src/java/com/personalprofile/bean/ProfileBean.java` |
| Handle HTML form submission using a Servlet | `src/java/com/personalprofile/servlet/ProfileServlet.java` |
| Insert submitted profile data using JDBC | `src/java/com/personalprofile/dao/ProfileDAO.java` |
| Display saved profile details | `web/profile.jsp` |
| List profiles retrieved from the database | `web/viewProfiles.jsp` |
| Add a unique feature | Search by name / Student ID, delete profile and upload photo |

## Project structure

```text
PersonalProfileWebApp/
├── database/
│   ├── README.md
│   ├── schema.sql
│   └── migration_add_profile_photo.sql
├── src/java/com/personalprofile/
│   ├── bean/ProfileBean.java
│   ├── dao/ProfileDAO.java
│   ├── servlet/ProfileServlet.java
│   └── util/DBUtil.java
├── vercel-preview/index.html
├── web/
│   ├── css/style.css
│   ├── WEB-INF/
│   │   ├── lib/
│   │   └── web.xml
│   ├── index.html
│   ├── profile.jsp
│   ├── viewProfiles.jsp
│   └── database-error.jsp
├── Dockerfile
├── pom.xml
├── start.sh
└── README.md
```

## Database setup

The application expects a PostgreSQL database named `student_profiles` with a table named `profiles`.

For a new database:
1. Create the `student_profiles` database in Neon (or another PostgreSQL provider).
2. Open the database SQL editor.
3. Run [`database/schema.sql`](database/schema.sql).

For an existing database:
1. Open the SQL Editor for the **same database and branch used by the Render application**.
2. Run [`database/migration_add_profile_photo.sql`](database/migration_add_profile_photo.sql) once to add the photo columns.
3. Keep the database connection in the Render `DATABASE_URL` environment variable.

Profile photos are stored in PostgreSQL as binary data (`BYTEA`). Supported image formats are JPEG, PNG and WebP, with a maximum upload size of 2 MB.

The application reads its database connection from environment variables. **Do not commit database passwords, connection strings or other secrets to this repository.**

## Run locally with NetBeans 8.2 and GlassFish 4.1.1

A dedicated Ant build file is provided for the original NetBeans/GlassFish workflow. Follow the complete [NetBeans + GlassFish setup guide](NETBEANS_GLASSFISH_SETUP.md). The Ant build creates `dist/PersonalProfileWebApp.war` and downloads the PostgreSQL JDBC driver into `web/WEB-INF/lib` on the first build if it is not already present.

1. Open the project in NetBeans 8.2.
2. Ensure GlassFish 4.1.1 is configured.
3. Download a compatible PostgreSQL JDBC 42.7.x driver from [jdbc.postgresql.org](https://jdbc.postgresql.org/download/).
4. Add the JDBC JAR to the project libraries or place it in `web/WEB-INF/lib`.
5. Set `DATABASE_URL` in the environment available to GlassFish.
6. Clean and Build the project, then run it on GlassFish.

> **Note:** The Ant / NetBeans setup and the Maven cloud build are separate build paths. Maven includes the PostgreSQL JDBC dependency from `pom.xml`; the local GlassFish project needs the driver available in its libraries.

## Deployment

### Render — Java application

The Java Servlet/JSP application is deployed to Render using the root `Dockerfile`. Maven builds the WAR, and Tomcat 9 runs the application.

- Live application: [MySpace Profile Management](https://myspace-profile-management.onrender.com/)
- Configure `DATABASE_URL` in the Render service's environment variables.
- Keep the connection string private and redeploy after changing it.

### Vercel — preview landing page

Vercel hosts a lightweight landing page that links to the deployed Java application. The Servlet/JSP backend itself runs on Render.

- Preview page: [MySpace Preview](https://myspace-personal-profile-preview.vercel.app/)

## Important source files

- [`ProfileBean.java`](src/java/com/personalprofile/bean/ProfileBean.java) — profile model, including photo data and content type.
- [`ProfileServlet.java`](src/java/com/personalprofile/servlet/ProfileServlet.java) — handles profile submission, photo upload, listing, searching, deletion and photo display.
- [`ProfileDAO.java`](src/java/com/personalprofile/dao/ProfileDAO.java) — database insert, photo retrieval, search/list and delete operations.
- [`DBUtil.java`](src/java/com/personalprofile/util/DBUtil.java) — creates the PostgreSQL JDBC connection.
- [`profile.jsp`](web/profile.jsp) — displays the saved profile and photo.
- [`viewProfiles.jsp`](web/viewProfiles.jsp) — lists, searches and deletes saved profiles.
- [`schema.sql`](database/schema.sql) — creates the database table and photo columns.
- [`migration_add_profile_photo.sql`](database/migration_add_profile_photo.sql) — adds photo columns to an existing database.

## Security notes

- Database credentials are supplied through environment variables.
- SQL operations use prepared statements.
- Photo uploads are limited to JPG, PNG and WebP, up to 2 MB.
- Do not upload passwords, API keys or private connection strings to GitHub.
- Use sample or authorised data when demonstrating the application.

---

**Course:** CSC584 — Enterprise Programming  
**Project:** MySpace — Profile Management System
