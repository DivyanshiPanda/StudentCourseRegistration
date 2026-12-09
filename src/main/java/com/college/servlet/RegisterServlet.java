package com.college.servlet;

import com.college.dao.StudentDAO;
import com.college.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String mobile = request.getParameter("mobile");

        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()
                || mobile == null || mobile.trim().isEmpty()) {

            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("register.jsp")
                   .forward(request, response);
            return;
        }

        Student student = new Student();

        student.setName(name.trim());
        student.setEmail(email.trim());
        student.setPassword(password);
        student.setMobile(mobile.trim());

        boolean success = studentDAO.registerStudent(student);

        if (success) {
            response.sendRedirect("login.jsp?success=registered");
        } else {
            request.setAttribute("error",
                    "Registration failed. Email may already exist.");

            request.getRequestDispatcher("register.jsp")
                   .forward(request, response);
        }
    }
}