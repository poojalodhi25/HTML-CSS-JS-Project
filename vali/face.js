document.addEventListener("DOMContentLoaded", function() {
    // 1. Toggle the birthday info popup
    const infoButton = document.getElementById('w_a');
    const infoBox = document.querySelector('.a_cont');
    const closeButton = document.querySelector('.b_ok');

    infoButton.addEventListener('click', function(event) {
        event.preventDefault(); // Prevent the link from navigating
        infoBox.style.display = 'block'; // Show the info box
    });

    closeButton.addEventListener('click', function() {
        infoBox.style.display = 'none'; // Hide the info box
    });

    // 2. Simple form validation
    const signUpForm = document.querySelector('.right form');
    const signUpButton = document.querySelector('input[type="submit"]');
    const inputFields = document.querySelectorAll('.right input');

    signUpButton.addEventListener('click', function(event) {
        event.preventDefault(); // Prevent the form from submitting immediately

        let formValid = true;
        inputFields.forEach(function(input) {
            if (input.value.trim() === "") {
                formValid = false;
                input.style.border = '2px solid red'; // Highlight invalid fields
            } else {
                input.style.border = ''; // Reset valid field border
            }
        });

        if (formValid) {
            // If all fields are valid, show a success message or proceed
            alert('Form submitted successfully!');
            signUpForm.submit(); // Proceed with form submission
        } else {
            alert('Please fill in all the required fields!');
        }
    });

    // 3. Dynamic background color change on hover
    const signUpLink = document.querySelector('#cp');
    
    signUpLink.addEventListener('mouseover', function() {
        signUpLink.style.color = '#4267b2'; // Change color on hover
    });

    signUpLink.addEventListener('mouseout', function() {
        signUpLink.style.color = ''; // Reset color when mouse leaves
    });

    // 4. Display a custom message when a user clicks on a checkbox (optional)
    const genderRadios = document.querySelectorAll('input[name="gender"]');
    genderRadios.forEach(function(radio) {
        radio.addEventListener('change', function() {
            if (radio.checked) {
                alert('Gender selected: ' + radio.value); // Show gender choice
            }
        });
    });
});
