<script>
    $(document).ready(function () {
        $("#registerButton").click(function (event) {
            // Prevent the default form submission behavior
            event.preventDefault();

            // Serialize the form data
            var formData = $("#registrationForm").serialize();

            // Make an AJAX POST request
            $.ajax({
                type: "POST",
                url: "http://localhost:8080/api/cities",
                data: JSON.stringify(formData),
                 contentType: "application/json",
                success: function (response) {
                    // Handle the success response from the server (e.g., show a success message)
                    alert("Registration successful!");

                    // Optionally, reset the form fields
                    $("#registrationForm")[0].reset();
                },
                error: function (xhr, status, error) {
                    // Handle errors (e.g., show an error message)
                    alert("Registration failed. Error: " + error);
                }
            });
        });
    });
</script>