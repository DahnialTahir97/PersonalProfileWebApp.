-- Create a Neon database named student_profiles, then run this SQL inside it.
CREATE TABLE IF NOT EXISTS profiles (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  student_id VARCHAR(30) NOT NULL UNIQUE,
  program VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL,
  hobbies TEXT,
  introduction VARCHAR(600) NOT NULL,
  photo_data BYTEA,
  photo_content_type VARCHAR(50),
  created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);
ALTER TABLE profiles ADD COLUMN IF NOT EXISTS photo_data BYTEA;
ALTER TABLE profiles ADD COLUMN IF NOT EXISTS photo_content_type VARCHAR(50);
CREATE INDEX IF NOT EXISTS idx_profiles_name_lower ON profiles (LOWER(name));
CREATE INDEX IF NOT EXISTS idx_profiles_student_id ON profiles (student_id);
