function loadAllEnrollments() {
    fetch(`http://localhost:8080/api/enrollments`, {
        method: "GET",
        headers: {
            "Content-Type": "application/json"
        }
    })
        .then(res => res.json())
        .then(data => {
            const tbody = document.getElementById("enrollTableBody");
            tbody.innerHTML = "";

            if (data.length == 0) {
                tbody.innerHTML =
                    "<tr><td colspan='5'>No enrollments found</td></tr>";
                return;
            }

            data.forEach(e => {
                const row = `
                    <tr>
                        <td>${e.enrollmentId}</td>
                        <td>${e.student ? e.student.name : 'Student has removed'}</td>
                        <td>${e.course ? e.course.courseName : 'Course has removed'}</td>
                        <td>${e.course ? e.course.credits : 'N/A'}</td>
                        <td>${e.grade || 'Not Assigned'}</td>
                    </tr>
                `;
                tbody.innerHTML += row;
            });
        })
        .catch(() => alert("Error loading enrollments"));
}

// Load all enrollments when page loads
document.addEventListener('DOMContentLoaded', function() {
    loadAllEnrollments();
});
