package com.college.servlet;

import com.college.dao.CourseDAO;
import com.college.model.Course;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/checkSeats")
public class SeatCheckServlet extends HttpServlet {

    private CourseDAO courseDAO;

    @Override
    public void init() {
        courseDAO = new CourseDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            int courseId = Integer.parseInt(
                    request.getParameter("courseId"));

            Course course = courseDAO.getCourseById(courseId);

            if (course != null) {
                response.getWriter().write(
                    "{\"availableSeats\":"
                    + course.getAvailableSeats() + "}"
                );
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write(
                    "{\"error\":\"Course not found\"}"
                );
            }

        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(
                "{\"error\":\"Invalid course ID\"}"
            );
        }
    }
}