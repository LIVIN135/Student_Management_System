function checkLogin() {
    const admin = localStorage.getItem("admin");
    if (!admin) {
        window.location.href = "login.html";
    }
}

function logout() {
    localStorage.removeItem("admin");
    window.location.href = "login.html";
}
