$(document).ready(function () {

    // Student registration form validation
    $("form[action='register']").submit(function (event) {

        let name = $("input[name='name']").val().trim();
        let email = $("input[name='email']").val().trim();
        let password = $("input[name='password']").val();
        let mobile = $("input[name='mobile']").val().trim();

        if (name === "" || email === "" ||
            password === "" || mobile === "") {

            alert("Please fill in all fields.");
            event.preventDefault();
            return;
        }

        if (password.length < 6) {
            alert("Password must contain at least 6 characters.");
            event.preventDefault();
            return;
        }

        if (!/^[0-9]{10,15}$/.test(mobile)) {
            alert("Enter a valid mobile number.");
            event.preventDefault();
        }
    });

    // Login form validation
    $("form[action='login']").submit(function (event) {

        let email = $("input[name='email']").val().trim();
        let password = $("input[name='password']").val();

        if (email === "" || password === "") {
            alert("Email and password are required.");
            event.preventDefault();
        }
    });
        // AJAX seat availability check
    $(".check-seats").click(function () {

        let courseId = $(this).data("course-id");
        let result = $("#seat-result-" + courseId);

        $.ajax({
            url: "checkSeats",
            type: "GET",
            data: {
                courseId: courseId
            },

            success: function (response) {

                if (response.availableSeats > 0) {
                    result.text(
                        response.availableSeats + " seats available"
                    );
                } else {
                    result.text("No seats available");
                }
            },

            error: function () {
                result.text("Unable to check seat availability.");
            }
        });

    });

});