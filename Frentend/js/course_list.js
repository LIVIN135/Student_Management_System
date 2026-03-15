window.onload = function () {
    fetchCourses();
};

function fetchCourses() {
    fetch("http://localhost:8080/api/courses")
        .then(response => response.json())
        .then(data => {
            const tbody = document.querySelector("#courseTable tbody");
            tbody.innerHTML = "";
            data.forEach(course => {
                const row = document.createElement("tr");
                row.innerHTML=(`
                    <td>${course.courseId}</td>
                    <td>${course.courseName}</td>
                    <td>${course.credits}</td>
                    <td>
                        <button onclick="deleteCourse(${course.courseId})">
                            Delete
                        </button>
                    </td>
                `);
                tbody.appendChild(row);
            })
        })
        .catch(error => console.error("Error fetching courses:", error));
}

function deleteCourse(id) {
    if (!confirm("Are you sure you want to delete this course?")) {
        return;
    }
    fetch(`http://localhost:8080/api/courses/${id}`, {
        method: "DELETE"
    }).then(() => {
        alert("Course deleted successfully");
        fetchCourses();
    })
    .catch(error => console.error("Delete error:", error));
}