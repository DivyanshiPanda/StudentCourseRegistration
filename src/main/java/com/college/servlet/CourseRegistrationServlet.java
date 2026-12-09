package com.college.servlet;

import com.college.dao.RegistrationDAO;
import com.college.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/registerCourse")
public class CourseRegistrationServlet extends HttpServlet {

    private RegistrationDAO registrationDAO;

    @Override
    public void init() {
        registrationDAO = new RegistrationDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Student student = (Student) session.getAttribute("student");

        try {

            int courseId = Integer.parseInt(
                    request.getParameter("courseId"));

            boolean success = registrationDAO.registerForCourse(
                    student.getId(), courseId);

            if (success) {
                response.sendRedirect("mycourses?success=registered");
            } else {
                response.sendRedirect("courses?error=registration");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("courses?error=invalid");
        }
    }
}