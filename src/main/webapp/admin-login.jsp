<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>EduTrack | Admin Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<header>
    <h2>EduTrack</h2>
    <nav>
        <a href="index.jsp">Home</a>
    </nav>
</header>

<main>

    <section class="form-container">

        <h1>Admin Login</h1>
        <p>Login to manage courses and student registrations.</p>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error">${error}</p>
        <% } %>

        <form action="adminLogin" method="post">

            <label>Username</label>
            <input type="text" name="username" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit" class="btn">Admin Login</button>

        </form>

    </section>

</main>

<footer>
    <p>&copy; 2026 EduTrack. All rights reserved.</p>
</footer>

</body>
</html>