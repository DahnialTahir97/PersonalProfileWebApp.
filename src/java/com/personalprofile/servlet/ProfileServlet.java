package com.personalprofile.servlet;

import com.personalprofile.bean.ProfileBean;
import com.personalprofile.dao.ProfileDAO;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet(name = "ProfileServlet", urlPatterns = {
    "/submit-profile", "/profiles", "/delete-profile", "/profile-photo"
})
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 2 * 1024 * 1024,
        maxRequestSize = 3 * 1024 * 1024)
public class ProfileServlet extends HttpServlet {
    private final ProfileDAO profileDAO = new ProfileDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        if ("/profile-photo".equals(request.getServletPath())) {
            showProfilePhoto(request, response);
            return;
        }
        String keyword = request.getParameter("q");
        try {
            List<ProfileBean> profiles = profileDAO.findAll(keyword);
            request.setAttribute("profiles", profiles);
            request.setAttribute("keyword", keyword == null ? "" : keyword);
            request.getRequestDispatcher("/viewProfiles.jsp").forward(request, response);
        } catch (SQLException ex) {
            request.setAttribute("errorMessage", safeMessage(ex));
            request.getRequestDispatcher("/database-error.jsp").forward(request, response);
        }
    }

    private void showProfilePhoto(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            long id = Long.parseLong(request.getParameter("id"));
            ProfileBean photo = profileDAO.findPhoto(id);
            if (photo == null || photo.getPhotoData() == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            String type = photo.getPhotoContentType();
            if (!isAllowedImageType(type)) {
                response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
                return;
            }
            response.setContentType(type);
            response.setHeader("X-Content-Type-Options", "nosniff");
            response.setHeader("Cache-Control", "private, max-age=3600");
            response.setContentLength(photo.getPhotoData().length);
            try (OutputStream out = response.getOutputStream()) {
                out.write(photo.getPhotoData());
            }
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        } catch (SQLException ex) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String path = request.getServletPath();
        if ("/delete-profile".equals(path)) {
            deleteProfile(request, response);
            return;
        }

        ProfileBean profile = new ProfileBean();
        profile.setName(clean(request.getParameter("name")));
        profile.setStudentId(clean(request.getParameter("studentId")));
        profile.setProgram(clean(request.getParameter("program")));
        profile.setEmail(clean(request.getParameter("email")));
        profile.setIntroduction(clean(request.getParameter("introduction")));

        String[] selectedHobbies = request.getParameterValues("hobbies");
        StringBuilder hobbyText = new StringBuilder();
        if (selectedHobbies != null) {
            for (String hobby : selectedHobbies) {
                if (hobbyText.length() > 0) hobbyText.append(", ");
                hobbyText.append(clean(hobby));
            }
        }
        profile.setHobbies(hobbyText.toString());

        try {
            Part photoPart = request.getPart("photo");
            if (photoPart != null && photoPart.getSize() > 0) {
                String contentType = photoPart.getContentType();
                if (!isAllowedImageType(contentType)) {
                    request.setAttribute("errorMessage", "Please upload a JPG, PNG or WebP image.");
                    request.getRequestDispatcher("/database-error.jsp").forward(request, response);
                    return;
                }
                if (photoPart.getSize() > 2 * 1024 * 1024) {
                    request.setAttribute("errorMessage", "The profile photo must be 2 MB or smaller.");
                    request.getRequestDispatcher("/database-error.jsp").forward(request, response);
                    return;
                }
                profile.setPhotoData(readPart(photoPart));
                profile.setPhotoContentType(contentType);
            }
        } catch (IllegalStateException ex) {
            request.setAttribute("errorMessage", "The uploaded file is too large. Maximum size is 2 MB.");
            request.getRequestDispatcher("/database-error.jsp").forward(request, response);
            return;
        }

        if (profile.getName().isEmpty() || profile.getStudentId().isEmpty()
                || profile.getProgram().isEmpty() || profile.getEmail().isEmpty()
                || profile.getIntroduction().isEmpty()) {
            request.setAttribute("errorMessage", "Please complete all required profile fields.");
            request.getRequestDispatcher("/database-error.jsp").forward(request, response);
            return;
        }

        try {
            profileDAO.insert(profile);
            request.setAttribute("profile", profile);
            request.getRequestDispatcher("/profile.jsp").forward(request, response);
        } catch (SQLException ex) {
            request.setAttribute("errorMessage", "23505".equals(ex.getSQLState())
                    ? "This Student ID is already registered. Please use a unique Student ID."
                    : safeMessage(ex));
            request.getRequestDispatcher("/database-error.jsp").forward(request, response);
        }
    }

    private byte[] readPart(Part part) throws IOException {
        try (java.io.InputStream input = part.getInputStream();
             java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            return output.toByteArray();
        }
    }

    private boolean isAllowedImageType(String type) {
        return "image/jpeg".equalsIgnoreCase(type) || "image/png".equalsIgnoreCase(type)
                || "image/webp".equalsIgnoreCase(type);
    }

    private void deleteProfile(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try {
            long id = Long.parseLong(request.getParameter("id"));
            profileDAO.delete(id);
            response.sendRedirect(request.getContextPath() + "/profiles");
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid profile ID.");
        } catch (SQLException ex) {
            request.setAttribute("errorMessage", safeMessage(ex));
            request.getRequestDispatcher("/database-error.jsp").forward(request, response);
        }
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private String safeMessage(SQLException ex) {
        String message = ex.getMessage();
        return message == null ? "A database error occurred. Check the database configuration and schema." : message;
    }
}
