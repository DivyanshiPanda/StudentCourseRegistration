<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>EduTrack | Courses</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/style.css">
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="js/script.js"></script>
</head>

<body>

<header>
    <h2>EduTrack</h2>
    <nav>
        <a href="courses">Courses</a>
        <a href="mycourses">My Courses</a>
        <a href="logout">Logout</a>
    </nav>
</header>

<main class="page-container">

    <h1>Explore Courses</h1>
    <p>Find the right course for your learning journey.</p>

    <c:if test="${param.error == 'registration'}">
        <p class="error">
            Registration failed. You may already be registered or no seats are available.
        </p>
    </c:if>

    <c:if test="${param.error == 'invalid'}">
        <p class="error">Invalid course selection.</p>
    </c:if>

    <form action="courses" method="get" class="search-form">

        <input type="text" name="search"
               placeholder="Search courses..."
               value="${param.search}">

        <select name="sort">
            <option value="">Sort By</option>
            <option value="name">Course Name</option>
            <option value="seats">Available Seats</option>
        </select>

        <button type="submit" class="btn">Search</button>

    </form>

    <div class="course-container">

        <c:forEach var="course" items="${courses}">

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
                    <strong>Total Seats:</strong>
                    <c:out value="${course.totalSeats}"/>
                </p>

                <p>
                    <strong>Available Seats:</strong>
                    <c:out value="${course.availableSeats}"/>
                </p>
                <button type="button"
        class="btn check-seats"
        data-course-id="${course.id}">
    Check Live Availability
</button>

<p id="seat-result-${course.id}"></p>

                <c:choose>
                    <c:when test="${course.availableSeats > 0}">

                        <form action="registerCourse" method="post">
                            <input type="hidden" name="courseId"
                                   value="${course.id}">

                            <button type="submit" class="btn">
                                Register Now
                            </button>
                        </form>

                    </c:when>

                    <c:otherwise>
                        <button class="btn" disabled>
                            Seats Full
                        </button>
                    </c:otherwise>
                </c:choose>

            </div>

        </c:forEach>

        <c:if test="${empty courses}">
            <p>No courses found.</p>
        </c:if>

    </div>

</main>

<footer>
    <p>&copy; 2026 EduTrack. All rights reserved.</p>
</footer>

</body>
</html>