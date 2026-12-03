# Neon database setup

1. Create a PostgreSQL database named `student_profiles` in Neon.
2. Open that database's SQL Editor and run `schema.sql`.
3. Copy the Neon PostgreSQL connection string (use SSL).
4. Add it to the Render web service as the environment variable `DATABASE_URL`.

Expected format:
`postgresql://USER:PASSWORD@HOST/student_profiles?sslmode=require`

Never commit the connection string or password to GitHub.
