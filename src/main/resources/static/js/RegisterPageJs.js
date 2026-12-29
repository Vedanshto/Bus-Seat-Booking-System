document.getElementById("bookingForm").onsubmit = (e) => {

    const password = document.getElementById("password").value;
    const confirm = document.getElementById("confirm").value;

    if (password !== confirm) {
        e.preventDefault();
        document.getElementById("error").textContent =
            "Passwords don't match.";

        return;
    }
};