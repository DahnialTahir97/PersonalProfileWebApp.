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
- PostgreSQL (Neon) and JDBC
- NetBeans 8.2 / GlassFish 4.1.1 (local development)
- Maven, Docker and Render (hosted deployment)

## Database — Neon

This project uses **Neon Serverless PostgreSQL** as its hosted database.

- **Provider:** [Neon Console](https://console.neon.tech/)
- **Project Dashboard:** [Open MySpace database project](https://console.neon.tech/app/projects/nameless-cell-35439008)
- **Neon Link:** https://console.neon.tech/app/projects/nameless-cell-35439008/branches/br-hidden-sea-bb2yy6g9/tables?database=student_profiles&schema=public&tab=data&table=profiles
- **Database:** `student_profiles`
- **Neon branch:** `myspace-profileDB`
- **Table:** `profiles`
- **Connection:** The application reads the PostgreSQL connection string from the `DATABASE_URL` environment variable.

The database schema is available in [database/schema.sql](database/schema.sql). Run the schema in the Neon `student_profiles` database when setting up a fresh database.

For security, the actual Neon connection string and password are not included in this repository. Configure `DATABASE_URL` in the deployment environment instead.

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
3. Configure the PostgreSQL JDBC driver.
4. Set `DATABASE_URL` to the Neon PostgreSQL connection string.
5. Follow the [NetBeans and GlassFish setup guide](NETBEANS_GLASSFISH_SETUP.md).
6. Clean and Build, then Run the project.

## Online deployment

- **Application:** https://myspace-profile-management.onrender.com/
- **Preview:** https://myspace-personal-profile-preview.vercel.app/

The Java Servlet/JSP application runs on Render and connects to Neon PostgreSQL. Vercel hosts a preview landing page.

## Important files

- [ProfileBean.java](src/java/com/personalprofile/bean/ProfileBean.java)
- [ProfileServlet.java](src/java/com/personalprofile/servlet/ProfileServlet.java)
- [ProfileDAO.java](src/java/com/personalprofile/dao/ProfileDAO.java)
- [profile.jsp](web/profile.jsp)
- [viewProfiles.jsp](web/viewProfiles.jsp)
- [Database schema](database/schema.sql)

**Security:** Never commit database passwords, connection strings or API keys to GitHub.


## Management Dashboards

- **Neon Database Dashboard:** [Open Neon Console](https://console.neon.tech/app/projects/nameless-cell-35439008)
- **Vercel Dashboard:** [Open Vercel Dashboard](https://vercel.com/dashboard)
- **Render Dashboard:** [Open Render Dashboard](https://dashboard.render.com/)

These dashboard links may require signing in to the relevant account.
