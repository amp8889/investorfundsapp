const AUTH_URL = "http://localhost:8080/api/v1/users/login";

document.addEventListener("DOMContentLoaded", () => {

    const loginForm = document.getElementById("loginForm");

    loginForm.addEventListener("submit", (e) => {
        e.preventDefault();

        const credentials = {
            userEmail: document.getElementById("loginEmail").value,
            password: document.getElementById("loginPassword").value
        };

        let xhr = new XMLHttpRequest();
        xhr.onreadystatechange = () => {
            if (xhr.readyState === 4) {
                if (xhr.status === 200) {
                    const user = JSON.parse(xhr.responseText);

                    sessionStorage.setItem("userId", user.id);
                    sessionStorage.setItem("userEmail", user.userEmail);
                    sessionStorage.setItem("userRole", user.userRole);

                    switch (user.userRole) {
                        case "ADMIN":
                            window.location.href = "adminDashboard.html";
                            break;
                        case "USER":
                            window.location.href = "userDashboard.html";
                            break;
                        default:
                            window.location.href = "adminDashboard.html";
                    }
                } else {
                    document.getElementById("loginError").style.display = "block";
                }
            }
        };

        xhr.open("POST", AUTH_URL);
        xhr.setRequestHeader("Content-Type", "application/json");
        xhr.send(JSON.stringify(credentials));
    });
});