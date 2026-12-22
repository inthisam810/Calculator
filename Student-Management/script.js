// 1. Get HTML elements

const studentForm = document.getElementById("studentForm");

const studentName = document.getElementById("studentName");

const studentCourse = document.getElementById("studentCourse");

const studentEmail = document.getElementById("studentEmail");

const studentList = document.getElementById("studentList");


// 2. Store student records

let students = [];


// 3. Add student

studentForm.addEventListener("submit", function(event) {

    event.preventDefault();

    const newStudent = {

        id: Date.now(),

        name: studentName.value,

        course: studentCourse.value,

        email: studentEmail.value

    };

    students.push(newStudent);

    displayStudents();

    studentForm.reset();

});


// 4. Display students

function displayStudents() {

    studentList.innerHTML = "";

    students.forEach(function(student) {

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${student.name}</td>
            <td>${student.course}</td>
            <td>${student.email}</td>
            <td>
                <button onclick="deleteStudent(${student.id})">
                    Delete
                </button>
            </td>
        `;

        studentList.appendChild(row);

    });

}


// 5. Delete student

function deleteStudent(id) {

    students = students.filter(function(student) {

        return student.id !== id;

    });

    displayStudents();

}