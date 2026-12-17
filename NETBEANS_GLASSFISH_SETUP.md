# Run MySpace with NetBeans 8.2 and GlassFish 4.1.1

This guide is for the original Ant-based NetBeans project. The Render deployment remains separate and continues to use Maven/Tomcat.

## Requirements

- JDK 8
- NetBeans IDE 8.2 with Java Web support
- GlassFish Server 4.1.1
- Internet access on the first Ant build so the PostgreSQL JDBC driver can be downloaded
- Neon PostgreSQL database `student_profiles` with the `profiles` table and photo columns

## 1. Open the project

1. Download or clone this repository.
2. In NetBeans, choose **File → Open Project**.
3. Select the folder containing `nbproject/project.xml`.
4. Confirm that NetBeans recognises it as a Web Application.

## 2. Register GlassFish 4.1.1

1. Open **Services → Servers**.
2. Add or select **GlassFish Server 4.1.1**.
3. Start the server and confirm its domain is running.
4. Keep the server registration local to your NetBeans installation. Do not commit machine-specific server paths or private properties to GitHub.

## 3. Configure the PostgreSQL JDBC driver

The Ant build downloads PostgreSQL JDBC Driver 42.7.4 automatically into:

`web/WEB-INF/lib/postgresql-42.7.4.jar`

If the download is blocked, download the PostgreSQL JDBC 42.7.x JAR from https://jdbc.postgresql.org/download/ and place it in `web/WEB-INF/lib/`.

## 4. Configure Neon connection

The application reads the database connection from environment variables. On Windows, open Command Prompt and set the connection string for your Windows user:

```bat
setx DATABASE_URL "postgresql://YOUR_USER:YOUR_PASSWORD@YOUR_NEON_HOST/student_profiles?sslmode=require"
```

Replace the placeholders with the connection string for the **MySpace branch** and database `student_profiles` in Neon. Do not paste the real password into source code or commit it to GitHub.

After running `setx`:
1. Close NetBeans completely.
2. Reopen NetBeans so it receives the updated environment.
3. Restart GlassFish from NetBeans.

If you prefer not to store the connection string as a Windows user environment variable, configure the same `DATABASE_URL` in the GlassFish domain's environment before starting the domain.

## 5. Build the WAR in NetBeans

1. Right-click the project and choose **Clean and Build**.
2. The Ant build compiles the Java source and packages the web application.
3. The WAR file is created at `dist/PersonalProfileWebApp.war`.

You can also run the Ant target from the project directory:

```bat
ant clean war
```

## 6. Deploy to GlassFish

### Option A — GlassFish Admin Console

1. Open the GlassFish Admin Console, usually at http://localhost:4848.
2. Go to **Applications → Deploy**.
3. Select `dist/PersonalProfileWebApp.war`.
4. Set the application context root to `PersonalProfileWebApp` if prompted.
5. Complete deployment.

Open the application at:

`http://localhost:8080/PersonalProfileWebApp/`

### Option B — Ant deploy target

From Command Prompt, use the actual path to your GlassFish 4.1.1 `asadmin.bat`:

```bat
ant -Dglassfish.asadmin="C:/glassfish4/glassfish/bin/asadmin.bat" deploy
```

Change the path if GlassFish is installed in a different folder. The GlassFish domain must be running and its admin port must be accessible.

## 7. Test the assignment features

- Create a profile with and without a photo.
- Open **View saved profiles**.
- Search by full/partial name and Student ID.
- Delete a test profile.
- Check the saved row in Neon under `student_profiles → public → profiles`.

## Troubleshooting

- **PostgreSQL driver missing:** confirm the JAR exists in `web/WEB-INF/lib`, then Clean and Build.
- **Database is not configured:** check `DATABASE_URL` and restart NetBeans/GlassFish after changing Windows environment variables.
- **Connection refused / SSL error:** verify the Neon host, database name, branch connection string and `sslmode=require`.
- **Student ID already registered:** Student ID is unique. Use a new ID or remove the test record first.
- **Photo upload fails:** use JPG, PNG or WebP and keep the file at or below 2 MB.
- **JSP/Servlet deployment error:** confirm GlassFish 4.1.1 is running and the project targets Java EE 7 / Servlet 3.1.

## Important distinction

- **NetBeans + GlassFish:** local assignment environment, built as an Ant WAR.
- **Render:** hosted Java application, built with Maven and run on Tomcat.
- **Vercel:** preview landing page only.

Both deployments use the same Java source and PostgreSQL schema, but their server and build configurations are separate.
