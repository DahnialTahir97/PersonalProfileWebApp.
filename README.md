# MySpace — Profile Management System

**CSC584: Enterprise Programming | Assignment 1 Enhancement**

A Java web application for creating and managing student profiles using Java Servlet, JSP, JavaBean, JDBC and PostgreSQL.

## Features

- Create and save student profiles.
- Display a submitted profile.
- View all saved profiles.
- Search profiles by name or Student ID.
- Delete profiles.
- Upload an optional profile photo (JPG, PNG or WebP, maximum 2 MB).

## Technology

- Java 8
- Java Servlet 3.1 and JSP
- PostgreSQL and JDBC
- NetBeans 8.2 / GlassFish 4.1.1 (local development)
- Maven, Docker and Render (hosted deployment)

## Assignment requirements

| Requirement | Implementation |
|---|---|
| Database `student_profiles` and table `profiles` | `database/schema.sql` |
| JavaBean | `src/java/com/personalprofile/bean/ProfileBean.java` |
| Form handling Servlet | `src/java/com/personalprofile/servlet/ProfileServlet.java` |
| JDBC database operations | `src/java/com/personalprofile/dao/ProfileDAO.java` |
| Display submitted profile | `web/profile.jsp` |
| List saved profiles | `web/viewProfiles.jsp` |
| Unique features | Search and Delete |

## Run locally

1. Open the project in NetBeans 8.2.
2. Register and start GlassFish 4.1.1.
3. Configure the PostgreSQL JDBC driver and database connection.
4. Follow the [NetBeans and GlassFish setup guide](NETBEANS_GLASSFISH_SETUP.md).
5. Clean and Build, then Run the project.

The application uses a PostgreSQL database named `student_profiles`. Run [`database/schema.sql`](database/schema.sql) in the target database before using the application.

## Online deployment

- **Application:** https://myspace-profile-management.onrender.com/
- **Preview:** https://myspace-personal-profile-preview.vercel.app/

The Java Servlet/JSP application runs on Render. Vercel hosts a preview landing page.

## Important files

- [ProfileBean.java](src/java/com/personalprofile/bean/ProfileBean.java)
- [ProfileServlet.java](src/java/com/personalprofile/servlet/ProfileServlet.java)
- [ProfileDAO.java](src/java/com/personalprofile/dao/ProfileDAO.java)
- [profile.jsp](web/profile.jsp)
- [viewProfiles.jsp](web/viewProfiles.jsp)
- [Database schema](database/schema.sql)

**Security:** Never commit database passwords, connection strings or API keys to GitHub.
