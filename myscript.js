function showCourses() {
    fetch("http://localhost:8080/courses")
        .then((response) => response.json())
        .then((courses) => {

            const datatable = document.getElementById("coursetable");

            courses.forEach(course => {

                let row = `
                    <tr>
                        <td>${course.courseId}</td>
                        <td>${course.courseName}</td>
                        <td>${course.trainer}</td>
                        <td>${course.durationInWeeks}</td>
                    </tr>
                `;

                datatable.innerHTML += row;
            });
        })
        .catch(error => {
            console.error("Error fetching courses:", error);
        });
}


function showEnrolledStudents() {

    fetch("http://localhost:8080/courses/enrolled")
        .then(response => response.json())
        .then(students => {
          const dataTable = document.getElementById("enrolledtable");

            let rows = "";

            students.forEach(student => {
                rows += `
                    <tr>
                        <td>${student.name}</td>
                        <td>${student.emailId}</td>
                        <td>${student.courseName}</td>
                    </tr>
                `;
            });

            dataTable.innerHTML = rows;

        })
        .catch(error => {
            console.error("Error fetching enrolled students:", error);
        });
}


