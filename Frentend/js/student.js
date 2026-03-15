// const form = document.getElementById("studentForm");

// form.addEventListener("submit", function (e) {
//     e.preventDefault();

//     const student = {
//         name: document.getElementById("name").value,
//         email: document.getElementById("email").value,
//         phone: document.getElementById("phone").value,
//         department: document.getElementById("department").value
//     };

//     fetch("http://localhost:8080/api/students", {
//         method  :   "POST",
//         headers :   {
//                         "Content-Type": "application/json"
//                     },
//         body    :   JSON.stringify(student)
//     })
//     .then(response => response.json())
//     .then(data => {
//         document.getElementById("msg").innerText =
//             "Student added successfully!";
//         form.reset();
//     })
//     .catch(error => {
//         document.getElementById("msg").innerText =
//             "Error adding student";
//         console.error(error);
//     });
// });

const form = document.getElementById("studentForm");
const msg = document.getElementById("msg");

form.addEventListener("submit", function (e) {
    e.preventDefault();

    msg.innerText = "";

    const student = {
        name: document.getElementById("name").value.trim(),
        email: document.getElementById("email").value.trim(),
        phone: document.getElementById("phone").value.trim(),
        department: document.getElementById("department").value.trim()
    };

    if (!student.name || !student.email || !student.phone || !student.department) {
        msg.innerText = "All fields are required";
        msg.style.color = "red";
        return;
    }

    fetch("http://localhost:8080/api/students", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(student)
    })
    .then(async response => {
        if (!response.ok) {
            const error = await response.json();
            throw error;
        }
        return response.json();
    })
    .then(data => {
        msg.innerText = "Student added successfully!";
        msg.style.color = "green";
        form.reset();
    })
    .catch(error => {
        if (typeof error === "object") {
            msg.innerText = Object.values(error).join(", ");
        } else {
            msg.innerText = "Something went wrong";
        }
        msg.style.color = "red";
    });
});
