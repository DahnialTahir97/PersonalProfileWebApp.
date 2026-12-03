package com.personalprofile.servlet;

import com.personalprofile.bean.ProfileBean;
import com.personalprofile.dao.ProfileDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfileServlet", urlPatterns = {
    "/submit-profile", "/profiles", "/delete-profile"
})
public class ProfileServlet extends HttpServlet {
    private final ProfileDAO profileDAO = new ProfileDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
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