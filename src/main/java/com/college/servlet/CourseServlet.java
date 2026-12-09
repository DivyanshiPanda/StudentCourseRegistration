package com.college.servlet;

import com.college.dao.CourseDAO;
import com.college.model.Course;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/courses")
public class CourseServlet extends HttpServlet {

    private CourseDAO courseDAO;

    @Override
    public void init() {
        courseDAO = new CourseDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Course> courses = courseDAO.getAllCourses();

        String search = request.getParameter("search");
        String sort = request.getParameter("sort");

        if (search != null && !search.trim().isEmpty()) {

            courses = courses.stream()
                    .filter(course -> course.getName()
                            .toLowerCase()
                            .contains(search.trim().toLowerCase()))
                    .collect(Collectors.toList());
        }

        if ("name".equals(sort)) {

            courses.sort(
                    Comparator.comparing(Course::getName));

        } else if ("seats".equals(sort)) {

            courses.sort(
                    Comparator.comparingInt(Course::getAvailableSeats));
        }

        request.setAttribute("courses", courses);

        request.getRequestDispatcher("courses.jsp")
               .forward(request, response);
    }
}