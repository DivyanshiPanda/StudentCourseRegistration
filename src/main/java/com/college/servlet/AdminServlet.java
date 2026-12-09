package com.college.servlet;

import com.college.dao.CourseDAO;
import com.college.dao.RegistrationDAO;
import com.college.dao.StudentDAO;
import com.college.model.Course;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private CourseDAO courseDAO;
    private RegistrationDAO registrationDAO;
    private StudentDAO studentDAO;

    @Override
    public void init() {
        courseDAO = new CourseDAO();
        registrationDAO = new RegistrationDAO();
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Load all dashboard information
        request.setAttribute("courses", courseDAO.getAllCourses());

        request.setAttribute("registrations",
                registrationDAO.getAllRegistrations());

        request.setAttribute("students",
                studentDAO.getAllStudents());

        request.setAttribute("courseReport",
                registrationDAO.getCourseWiseReport());

        // Forward only after setting all attributes
        request.getRequestDispatcher("admin/dashboard.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if ("add".equals(action)) {

                Course course = new Course();

                course.setName(request.getParameter("name"));
                course.setInstructor(request.getParameter("instructor"));
                course.setDuration(request.getParameter("duration"));

                int totalSeats = Integer.parseInt(
                        request.getParameter("totalSeats"));

                if (totalSeats < 1) {
                    response.sendRedirect("admin?error=invalid");
                    return;
                }

                course.setTotalSeats(totalSeats);
                course.setAvailableSeats(totalSeats);

                courseDAO.addCourse(course);

            } else if ("update".equals(action)) {

                int id = Integer.parseInt(
                        request.getParameter("id"));

                int newTotalSeats = Integer.parseInt(
                        request.getParameter("totalSeats"));

                if (newTotalSeats < 1) {
                    response.sendRedirect("admin?error=invalid");
                    return;
                }

                // Get existing course information
                Course existingCourse = courseDAO.getCourseById(id);

                if (existingCourse == null) {
                    response.sendRedirect("admin?error=invalid");
                    return;
                }

                // Calculate already registered students
                int registeredStudents =
                        existingCourse.getTotalSeats()
                        - existingCourse.getAvailableSeats();

                // Do not allow total seats below registrations
                if (newTotalSeats < registeredStudents) {
                    response.sendRedirect("admin?error=invalid");
                    return;
                }

                Course course = new Course();

                course.setId(id);
                course.setName(request.getParameter("name"));
                course.setInstructor(request.getParameter("instructor"));
                course.setDuration(request.getParameter("duration"));

                course.setTotalSeats(newTotalSeats);

                // Preserve existing registrations
                course.setAvailableSeats(
                        newTotalSeats - registeredStudents);

                courseDAO.updateCourse(course);

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(
                        request.getParameter("id"));

                courseDAO.deleteCourse(id);

            } else {

                response.sendRedirect("admin?error=invalid");
                return;
            }

            response.sendRedirect("admin");

        } catch (NumberFormatException e) {

            response.sendRedirect("admin?error=invalid");
        }
    }
}