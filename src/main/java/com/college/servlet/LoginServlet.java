package com.college.servlet;

import com.college.dao.StudentDAO;
import com.college.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute("error",
                    "Email and password are required.");

            request.getRequestDispatcher("login.jsp")
                   .forward(request, response);
            return;
        }

        Student student = studentDAO.loginStudent(
                email.trim(), password);

        if (student != null) {

            HttpSession session = request.getSession();
            session.setAttribute("student", student);

            response.sendRedirect("courses");

        } else {

            request.setAttribute("error",
                    "Invalid email or password.");

            request.getRequestDispatcher("login.jsp")
                   .forward(request, response);
        }
    }
}