function validateDonorForm() {
    var name = document.getElementById("name").value.trim();
    var age = parseInt(document.getElementById("age").value, 10);
    var email = document.getElementById("email").value.trim();

    if (name === "") {
        alert("Full name is required.");
        return false;
    }
    if (isNaN(age) || age < 18 || age > 65) {
        alert("Donor age must be between 18 and 65.");
        return false;
    }
    if (email === "" || email.indexOf("@") < 1) {
        alert("Please enter a valid email address.");
        return false;
    }
    return true;
}
