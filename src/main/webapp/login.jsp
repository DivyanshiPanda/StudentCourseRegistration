<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>EduTrack | Login</title>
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
            <a href="index.jsp">Home</a>
            <a href="register.jsp">Register</a>
        </nav>
    </header>

    <main>
        <section class="form-container">

            <h1>Student Login</h1>
            <p>Welcome back! Login to access your courses.</p>

            <% if ("registered".equals(request.getParameter("success"))) { %>
                <p class="success">Registration successful! Please login.</p>
            <% } %>

            <% if (request.getAttribute("error") != null) { %>
                <p class="error">${error}</p>
            <% } %>

            <form action="login" method="post">

                <label>Email Address</label>
                <input type="email" name="email"
                       placeholder="Enter your email" required>

                <label>Password</label>
                <input type="password" name="password"
                       placeholder="Enter your password" required>

                <button type="submit" class="btn">Login</button>

            </form>

            <p>Don't have an account?
                <a href="register.jsp">Register here</a>
            </p>

        </section>
    </main>

    <footer>
        <p>&copy; 2026 EduTrack. All rights reserved.</p>
    </footer>

</body>
</html>