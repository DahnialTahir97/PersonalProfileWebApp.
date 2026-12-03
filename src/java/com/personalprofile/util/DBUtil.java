package com.personalprofile.util;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBUtil {
    private DBUtil() { }

    public static Connection getConnection() throws SQLException {
        String jdbcUrl = System.getenv("JDBC_DATABASE_URL");
        String databaseUrl = System.getenv("DATABASE_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        try {
            if (jdbcUrl != null && !jdbcUrl.trim().isEmpty()) {
                Class.forName("org.postgresql.Driver");
                return DriverManager.getConnection(jdbcUrl, username, password);
            }

            if (databaseUrl != null && !databaseUrl.trim().isEmpty()) {
                URI uri = URI.create(databaseUrl.replace("postgres://", "postgresql://"));
                String userInfo = uri.getUserInfo();
                if (userInfo != null) {
                    String[] credentials = userInfo.split(":", 2);
                    username = URLDecoder.decode(credentials[0], "UTF-8");
                    if (credentials.length > 1) {
                        password = URLDecoder.decode(credentials[1], "UTF-8");
                    }
                }
                String path = uri.getPath() == null ? "/student_profiles" : uri.getPath();
                String query = uri.getQuery();
                String url = "jdbc:postgresql://" + uri.getHost()
                        + (uri.getPort() > 0 ? ":" + uri.getPort() : "")
                        + path + (query == null ? "?sslmode=require" : "?" + query);
                Class.forName("org.postgresql.Driver");
                return DriverManager.getConnection(url, username, password);
            }

            String host = System.getenv("PGHOST");
            if (host != null && !host.trim().isEmpty()) {
                String port = valueOrDefault(System.getenv("PGPORT"), "5432");
                String db = valueOrDefault(System.getenv("PGDATABASE"), "student_profiles");
                username = System.getenv("PGUSER");
                password = System.getenv("PGPASSWORD");
                Class.forName("org.postgresql.Driver");
                return DriverManager.getConnection("jdbc:postgresql://" + host + ":" + port + "/" + db + "?sslmode=require", username, password);
            }
        } catch (ClassNotFoundException ex) {
            throw new SQLException("PostgreSQL JDBC driver is missing. Add the PostgreSQL JDBC JAR to WEB-INF/lib.", ex);
        } catch (Exception ex) {
            throw new SQLException("Unable to read the PostgreSQL connection settings.", ex);
        }

        throw new SQLException("Database is not configured. Set DATABASE_URL in the application environment.");
    }

    private static String valueOrDefault(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }
}
