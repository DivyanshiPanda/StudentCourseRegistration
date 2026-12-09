<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>EduTrack | My Courses</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<header>
    <h2>EduTrack</h2>
    <nav>
        <a href="courses">All Courses</a>
        <a href="mycourses">My Courses</a>
        <a href="logout">Logout</a>
    </nav>
</header>

<main class="page-container">

    <h1>My Registered Courses</h1>
    <p>Here are the courses you have enrolled in.</p>

    <c:if test="${param.success == 'registered'}">
        <p class="success">
            Successfully registered for the course!
        </p>
    </c:if>

    <div class="course-container">

        <c:forEach var="course" items="${myCourses}">

            <div class="course-card">

                <h2><c:out value="${course.name}"/></h2>

                <p>
                    <strong>Instructor:</strong>
                    <c:out value="${course.instructor}"/>
                </p>

                <p>
                    <strong>Duration:</strong>
                    <c:out value="${course.duration}"/>
                </p>

                <p>
                    <strong>Available Seats:</strong>
                    <c:out value="${course.availableSeats}"/>
                </p>

                <p class="success">Registration Confirmed</p>

            </div>

        </c:forEach>

        <c:if test="${empty myCourses}">
            <p>You have not registered for any courses yet.</p>
            <a href="courses" class="btn">Explore Courses</a>
        </c:if>

    </div>

</main>

<footer>
    <p>&copy; 2026 EduTrack. All rights reserved.</p>
</footer>

</body>
</html>