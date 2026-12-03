-- Run this once in the student_profiles database used by the MySpace app.
ALTER TABLE profiles ADD COLUMN IF NOT EXISTS photo_data BYTEA;
ALTER TABLE profiles ADD COLUMN IF NOT EXISTS photo_content_type VARCHAR(50);
