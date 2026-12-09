<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>EduTrack | Admin Dashboard</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

   <link rel="stylesheet" href="/StudentCourseRegistration/css/style.css">
</head>

<body>

<header>
    <h2>EduTrack Admin</h2>
    <nav>
        <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </nav>
</header>

<main class="page-container">

    <h1>Admin Dashboard</h1>
    <p>Manage courses and monitor student registrations.</p>

    <c:if test="${param.error == 'invalid'}">
        <p class="error">Please enter valid values.</p>
    </c:if>

    <!-- Add Course -->
    <section class="admin-section">
        <h2>Add New Course</h2>

        <form action="${pageContext.request.contextPath}/admin" method="post">
            <input type="hidden" name="action" value="add">

            <label>Course Name</label>
            <input type="text" name="name" required>

            <label>Instructor</label>
            <input type="text" name="instructor" required>

            <label>Duration</label>
            <input type="text" name="duration" required>

            <label>Total Seats</label>
            <input type="number" name="totalSeats" min="1" required>

            <button type="submit" class="btn">Add Course</button>
        </form>
    </section>

    <!-- Manage Courses -->
    <section class="admin-section">
        <h2>Manage Courses</h2>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Course Name</th>
                    <th>Instructor</th>
                    <th>Duration</th>
                    <th>Total Seats</th>
                    <th>Available Seats</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="course" items="${courses}">
                    <tr>
                        <td><c:out value="${course.id}"/></td>

                        <td>
                            <form action="${pageContext.request.contextPath}/admin"
                                  method="post">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="id" value="${course.id}">

                                <input type="text" name="name"
                                       value="${course.name}" required>

                        </td>

                        <td>
                                <input type="text" name="instructor"
                                       value="${course.instructor}" required>
                        </td>

                        <td>
                                <input type="text" name="duration"
                                       value="${course.duration}" required>
                        </td>

                        <td>
                                <input type="number" name="totalSeats"
                                       value="${course.totalSeats}"
                                       min="1" required>
                        </td>

                        <td>
                                <input type="number" name="availableSeats"
                                       value="${course.availableSeats}"
                                       min="0" max="${course.totalSeats}" required>
                        </td>

                        <td>
                                <button type="submit" class="btn">
                                    Update
                                </button>
                            </form>

                            <form action="${pageContext.request.contextPath}/admin"
                                  method="post"
                                  onsubmit="return confirm('Delete this course?');">

                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="${course.id}">

                                <button type="submit" class="btn">
                                    Delete
                                </button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </section>

    <!-- Student Registrations -->
    <section class="admin-section">
        <h2>Student Registrations</h2>

        <table>
            <thead>
                <tr>
                    <th>Registration ID</th>
                    <th>Student ID</th>
                    <th>Course ID</th>
                    <th>Registration Date</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="registration" items="${registrations}">
                    <tr>
                        <td><c:out value="${registration.id}"/></td>
                        <td><c:out value="${registration.studentId}"/></td>
                        <td><c:out value="${registration.courseId}"/></td>
                        <td><c:out value="${registration.registrationDate}"/></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </section>

    <!-- Registered Students -->
    <section class="admin-section">
        <h2>Registered Students</h2>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Mobile</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="student" items="${students}">
                    <tr>
                        <td><c:out value="${student.id}"/></td>
                        <td><c:out value="${student.name}"/></td>
                        <td><c:out value="${student.email}"/></td>
                        <td><c:out value="${student.mobile}"/></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </section>

    <!-- Course-wise Report -->
    <section class="admin-section">
        <h2>Course-wise Registration Report</h2>

        <table>
            <thead>
                <tr>
                    <th>Course Name</th>
                    <th>Total Registrations</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="report" items="${courseReport}">
                    <tr>
                        <td><c:out value="${report.key}"/></td>
                        <td><c:out value="${report.value}"/></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </section>

</main>

<footer>
    <p>&copy; 2026 EduTrack. All rights reserved.</p>
</footer>

</body>
</html>