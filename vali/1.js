// JavaScript code for form validation and actions

document.getElementById('login-form').addEventListener('submit', function(event) {
    event.preventDefault(); // Prevent form submission

    // Get the input values
    var email = document.getElementById('email').value;
    var password = document.getElementById('password').value;

    // Check if email and password are filled
    if (email === "" || password === "") {
        alert("Please enter both email and password.");
    } else {
        // Display a success message (You can add your own logic here)
        alert("Login successful!");

        // You can replace the above alert with any further logic, such as redirecting to another page
        // For example: window.location.href = "dashboard.html";
    }
});
