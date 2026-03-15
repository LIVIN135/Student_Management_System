function login() {
    const admin = {
        username: document.getElementById("username").value,
        password: document.getElementById("password").value
    };

    fetch("http://localhost:8080/api/admin/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(admin)
    })
    .then(res => res.json())
    .then(data => {
        if (data) {
            localStorage.setItem("admin", JSON.stringify(data));
            document.getElementById("msg").innerText = "Login Successful";
            window.location.href = "../html/dashboard.html";
        } else {
            document.getElementById("msg").innerText = "Invalid credentials";
        }
    });
}
