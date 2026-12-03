package com.personalprofile.dao;

import com.personalprofile.bean.ProfileBean;
import com.personalprofile.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    public ProfileBean insert(ProfileBean profile) throws SQLException {
        String sql = "INSERT INTO profiles (name, student_id, program, email, hobbies, introduction, photo_data, photo_content_type) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?) RETURNING id, created_at";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, profile.getName());
            statement.setString(2, profile.getStudentId());
            statement.setString(3, profile.getProgram());
            statement.setString(4, profile.getEmail());
            statement.setString(5, profile.getHobbies());
            statement.setString(6, profile.getIntroduction());
            if (profile.getPhotoData() == null) {
                statement.setNull(7, java.sql.Types.BINARY);
                statement.setNull(8, java.sql.Types.VARCHAR);
            } else {
                statement.setBytes(7, profile.getPhotoData());
                statement.setString(8, profile.getPhotoContentType());
            }
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    profile.setId(result.getLong("id"));
                    profile.setCreatedAt(result.getTimestamp("created_at"));
                }
            }
        }
        return profile;
    }

    public List<ProfileBean> findAll(String keyword) throws SQLException {
        List<ProfileBean> profiles = new ArrayList<ProfileBean>();
        boolean searching = keyword != null && !keyword.trim().isEmpty();
        String sql = "SELECT id, name, student_id, program, email, hobbies, introduction, created_at "
                + "FROM profiles "
                + (searching ? "WHERE LOWER(name) LIKE LOWER(?) OR LOWER(student_id) LIKE LOWER(?) " : "")
                + "ORDER BY created_at DESC";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            if (searching) {
                String value = "%" + keyword.trim() + "%";
                statement.setString(1, value);
                statement.setString(2, value);
            }
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    ProfileBean profile = new ProfileBean();
                    profile.setId(result.getLong("id"));
                    profile.setName(result.getString("name"));
                    profile.setStudentId(result.getString("student_id"));
                    profile.setProgram(result.getString("program"));
                    profile.setEmail(result.getString("email"));
                    profile.setHobbies(result.getString("hobbies"));
                    profile.setIntroduction(result.getString("introduction"));
                    profile.setCreatedAt(result.getTimestamp("created_at"));
                    profiles.add(profile);
                }
            }
        }
        return profiles;
    }

    public ProfileBean findPhoto(long id) throws SQLException {
        String sql = "SELECT photo_data, photo_content_type FROM profiles WHERE id = ?";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    ProfileBean profile = new ProfileBean();
                    profile.setPhotoData(result.getBytes("photo_data"));
                    profile.setPhotoContentType(result.getString("photo_content_type"));
                    return profile;
                }
            }
        }
        return null;
    }

    public boolean delete(long id) throws SQLException {
        String sql = "DELETE FROM profiles WHERE id = ?";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            return statement.executeUpdate() > 0;
        }
    }
}
