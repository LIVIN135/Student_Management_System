window.onload = function () {
    fetchStudents();
};

function fetchStudents() {
    fetch("http://localhost:8080/api/students")
        .then(response => response.json())
        .then(data => {
            const tbody = document.querySelector("#studentTable tbody");
            tbody.innerHTML = "";

            data.forEach(student => {
                const row = document.createElement("tr");

                row.innerHTML = `
                    <td>${student.studentId}</td>
                    <td>${student.name}</td>
                    <td>${student.email}</td>
                    <td>${student.phone}</td>
                    <td>${student.department}</td>
                    <td>
                        <button onclick="deleteStudent(${student.studentId})">
                            Delete
                        </button>
                    </td>
                `;

                tbody.appendChild(row);
            });
        })
        .catch(error => console.error("Error fetching students:", error));
}

function deleteStudent(id) {
    if (!confirm("Are you sure you want to delete this student?")) {
        return;
    }

    fetch(`http://localhost:8080/api/students/${id}`, {
        method: "DELETE"
    })
    .then(() => {
        alert("Student deleted successfully");
        fetchStudents(); // refresh table
    })
    .catch(error => console.error("Delete error:", error));
}

function searchStudents() {
    const keyword = document.getElementById("searchBox").value;

    fetch(`http://localhost:8080/api/students/search?keyword=${keyword}`)
        .then(res => res.json())
        .then(showStudents);
}

function filterByDepartment() {
    const dept = document.getElementById("deptBox").value;

    fetch(`http://localhost:8080/api/students/filter?dept=${dept}`)
        .then(res => res.json())
        .then(showStudents);
}

function showStudents(data) {
    const tbody = document.querySelector("#studentTable tbody");
    tbody.innerHTML = "";

    data.forEach(student => {
        const row = `
            <tr>
                <td>${student.studentId}</td>
                <td>${student.name}</td>
                <td>${student.email}</td>
                <td>${student.phone}</td>
                <td>${student.department}</td>
                <td>
                    <button onclick="editStudent(${student.studentId})">Edit</button>
                    <button onclick="deleteStudent(${student.studentId})">Delete</button>
                </td>
            </tr>
        `;
        tbody.innerHTML += row;
    });
}

