document.getElementById("courseForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const course = {
        courseName: document.getElementById("courseName").value,
        credits: document.getElementById("credits").value,
        // courseId: document.getElementById("courseId").value
    };

    fetch("http://localhost:8080/api/courses", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(course)
    })
    .then(res => res.json())
    .then(() => {
        document.getElementById("msg").innerText =
            "Course added successfully";
        this.reset();
    })
    .catch(() => {
        document.getElementById("msg").innerText =
            "Error adding course";
    });
});
