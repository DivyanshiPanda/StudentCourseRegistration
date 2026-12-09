<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>EduTrack | Register</title>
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
            <a href="login.jsp">Login</a>
        </nav>
    </header>

    <main>
        <section class="form-container">

            <h1>Create Account</h1>
            <p>Register to explore and join courses.</p>

            <% if (request.getAttribute("error") != null) { %>
                <p class="error">${error}</p>
            <% } %>

            <form action="register" method="post">

                <label>Full Name</label>
                <input type="text" name="name"
                       placeholder="Enter your full name" required>

                <label>Email Address</label>
                <input type="email" name="email"
                       placeholder="Enter your email" required>

                <label>Password</label>
                <input type="password" name="password"
                       placeholder="Create a password" required>

                <label>Mobile Number</label>
                <input type="tel" name="mobile"
                       placeholder="Enter your mobile number"
                       pattern="[0-9]{10,15}" required>

                <button type="submit" class="btn">Register</button>

            </form>

            <p>Already have an account?
                <a href="login.jsp">Login here</a>
            </p>

        </section>
    </main>

    <footer>
        <p>&copy; 2026 EduTrack. All rights reserved.</p>
    </footer>

</body>
</html>