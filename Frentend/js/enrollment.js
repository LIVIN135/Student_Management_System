document.getElementById("enrollForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const studentId = document.getElementById("studentId").value;
    const courseId = document.getElementById("courseId").value;
    const grade = document.getElementById("grade").value;

    fetch(`http://localhost:8080/api/enrollments?studentId=${studentId}&courseId=${courseId}&grade=${grade}`, {
        method: "POST"
    })
    .then(res => res.json())
    .then(() => {
        document.getElementById("msg").innerText =
            "Student enrolled successfully";
        this.reset();
    })
    .catch(() => {
        document.getElementById("msg").innerText =
            "Enrollment failed";
    });
});
