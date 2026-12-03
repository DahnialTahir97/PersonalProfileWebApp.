PostgreSQL JDBC driver for local NetBeans Ant/GlassFish execution:
Download the PostgreSQL JDBC 42.7.x JAR from https://jdbc.postgresql.org/download/ and place it in this folder (web/WEB-INF/lib). Then Clean and Build the project.
Render resolves the driver automatically through pom.xml. Never commit database passwords or connection strings.
