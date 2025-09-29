<template>

  <div>
    <h2>Student Page</h2>
    <h3>Get all the courses the student has enrolled in:</h3>
    <label>Student ID:</label>
    <input v-model="studentIdForSearchByStudent" />
    <button @click="fetchCoursesByStudent">Get Courses</button>
  </div>

  <div>
    <h3>Create Student</h3>
    <form @submit.prevent="createStudent">
      <label>First Name:</label>
      <input v-model="student.firstName" required />

      <label>Last Name:</label>
      <input v-model="student.lastName" required />

      <label>Date of Birth:</label>
      <input type="date" v-model="student.dateOfBirth" />

      <label>GPA:</label>
      <input v-model="student.gpa" required />

      <!--      <label>program:</label>-->
      <!--      <input v-model="student.program.name" required />-->

      <select>
        <option>Program 1</option>
        <option>Program 2</option>
      </select>

      <!--      <button type="submit">Save</button>-->
      <button @click="createStudent">Create New Student</button>
    </form>
  </div>

  <div>
    <h3>Delete Student</h3>
    <label>Student ID:</label>
    <input v-model="studentIdForDeleteS" />
    <button @click="deleteStudent(studentIdForDeleteS)">Delete Student</button>
  </div>

  <div>
    <h3>Get Student</h3>
    <label>Student ID:</label>
    <input v-model="studentIdForGet" />
    <label>First Name :</label>
    <input v-model="firstNameGet" />
    <label>Last Name:</label>
    <input v-model="lastNameGet" />
    <label>Date Of Birth:</label>
    <input type="date" v-model="dateOfBrithGet" />
    <button @click="getStudent(studentIdForGet)">Retrieve Student</button>
    <button @click="updateStudent(studentIdForGet)">Update Student</button>
  </div>



  <div>
    <h2>Course Page</h2>
    <h3>Get all students who are taking this course:</h3>
    <label>Course ID:</label>
    <input v-model="courseIdForSearchByCourse" />
    <button @click="fetchStudentsByCourse">Get Students</button>
  </div>
  <div>
    <h3>Create Course</h3>
    <form @submit.prevent="createCourse">
      <label>Course Name:</label>
      <input v-model="course.name" />
      <button @click="createCourse">Create New Course</button>
    </form>
  </div>

  <div>
    <h3>Delete Course</h3>
    <label>Course ID:</label>
    <input v-model="courseIdForDeleteC" />
    <button @click="deleteCourse(courseIdForDeleteC)">Delete Course</button>
  </div>

  <div>
    <h3>Get Course</h3>
    <label>Course ID:</label>
    <input v-model="courseIdForGet" />
    <label>Course Name:</label>
    <input v-model="courseNameForGet" />
    <button @click="getCourse(courseIdForGet)">Retrieve Course</button>
    <button @click="updateCourse(courseIdForGet)">Update Course</button>
  </div>




  <div>
    <h2>Enrollment</h2>
    <label>Student ID:</label>
    <input v-model="studentcourse.student.id" />
    <label>Course ID:</label>
    <input v-model="studentcourse.course.id" />
    <button @click="enroll(studentcourse.student.id, studentcourse.course.id)">Enroll Now!</button>
  </div>
  <div>
    <h2>Remove Enrollment</h2>
    <label>Course ID:</label>
    <input v-model="courseIdForDeleteSC" />
    <label>Student ID:</label>
    <input v-model="studentIdForDeleteSC" />
    <button @click="removeEnrollment(studentIdForDeleteSC, courseIdForDeleteSC)">Remove Enrollment</button>
  </div>

  <div>
    <h2>Program</h2>
    <h3>Fetch all students in the program:</h3>
    <label>Program ID:</label>
    <input v-model="programIdForSearchS"  />
    <button @click="getStudentsByProgramId(programIdForSearchS)">Search Students in the Program</button>

    <h3>Student Table</h3>

    <div v-if="this.studentsInProgram.length > 0">
      <h4>Students in Program {{ programIdForSearchS }}</h4>
      <table>
        <thead>
        <tr>
          <th>ID</th>
          <th>First Name</th>
          <th>Last Name</th>
          <th>Date of Birth</th>
        </tr>
        </thead>
        <tbody>
        <tr v-for="student in this.studentsInProgram" :key="student.id">
          <td>{{ student.id }}</td>
          <td>{{ student.firstName }}</td>
          <td>{{ student.lastName }}</td>
          <td>{{ student.dateOfBirth }}</td>
        </tr>
        </tbody>
      </table>
    </div>
  </div>


</template>
<script>
export default {
  name: "App",


  data() {
    return {
      student:{
        firstName:"",
        lastName:"",
        dateOfBirth:"",
        gpa:"",
        program: "",
      },
      course:{
        name:""
      },
      studentcourse: {
        student:{
          id:"",
        },
        course:{
          id:"",
        }
      },
      program: {
        id:"",
        name:""
      },
      studentIdForSearchByStudent:"",
      studentIdForDeleteSC:"",
      studentIdForEnroll:"",
      studentIdForDeleteS:"",
      studentIdForGet:"",
      firstNameGet:"",
      lastNameGet:"",
      dateOfBrithGet:"",

      courseIdForSearchByCourse:"",
      courseIdForDeleteSC:"",
      courseIdForEnroll:"",
      courseIdForDeleteC:"",
      courseIdForUpdate:"",
      courseIdForGet:"",
      courseNameForGet:"",


      programIdForSearchS: "",
      studentsInProgram:[{
        firstName:"",
        lastName:"",
      }],

      courses:[],
      students:[]
    };
  },
  methods: {
    /*
    *
    * 1) fetch all programs, courses, etc...
    * 2) build out dropdowns on the frontend to let user select program/course from the list
    *
    * */
    /*Student*/
    async createStudent() {
      let response = await fetch(`/api/student`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(this.student), // body data type must match "Content-Type" header
      });
      return response.json();
    },

    async updateStudent(studentIdForUpdate) {
      let response = await fetch(`api/student/${studentIdForUpdate}`, {
        method: "PUT",
        headers:{
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          id: studentIdForUpdate,
          firstName: this.firstNameGet,
          lastName: this.lastNameGet,
          dateOfBirth: this.dateOfBrithGet
        }),
      });
      if (response.ok) {
        console.log("Student with id: " + this.studentIdForUpdate + " updated successfully");
      } else {
        console.error("Failed to update Student with id: " + this.studentIdForUpdate, response.status);
      }
      return response.json();
    },

    async deleteStudent(studentIdForDeleteS) {
      let response = await fetch(`api/student/${studentIdForDeleteS}`, {
        method: "DELETE",
      });
      if (response.ok) {
        console.log("Student with id: " + this.studentIdForDeleteS + " removed successfully");
      } else {
        console.error("Failed to remove Student with id: " + this.studentIdForDeleteS, response.status);
      }
    },

    async getStudent(studentIdForGet) {
      let response = await fetch(`api/student/${studentIdForGet}`, {
        method: "GET",
      });getStudentsByProgramId
      if (response.ok) {
        let student = await response.json();
        this.firstNameGet = student.firstName;
        this.lastNameGet = student.lastName;
        if (student.dateOfBirth) {
          this.dateOfBirthGet = student.dateOfBirth.split("T")[0];
          // e.g. "2000-05-10T00:00:00.000Z" → "2000-05-10"
        }
        console.log("Student with id: " + this.studentIdForGet + " retrieved successfully");
      } else {
        console.error("Failed to get Student with id: " + this.studentIdForGet, response.status);
      }

    },

    async getStudentsByProgramId(programId) {
      let response = await fetch(`api/student/by-program/${programId}`,{
        method: "GET",
      });
      this.studentsInProgram = await response.json();

    },


    /*Course*/

    async createCourse() {
      let response = await fetch(`api/course`, {
            method: "POST",
            headers: {
              "Content-Type": "application/json",
            },
            body:JSON.stringify(this.course),
          }
      );
      return response.json()
    },

    async updateCourse(courseIdForUpdate) {
      let response = await fetch(`api/course/${courseIdForUpdate}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body:JSON.stringify({
          id:courseIdForUpdate,
          name: this.courseNameForGet
        }),
      });
      if (response.ok) {
        console.log("Course with id: " + this.courseIdForUpdate + " updated successfully");
      } else {
        console.error("Failed to update Student with id: " + this.courseIdForUpdate, response.status);
      }
      return response.json();
    },

    async deleteCourse(courseIdForDeleteC) {
      let response = await fetch(`api/course/${courseIdForDeleteC}`, {
        method: "DELETE",
      });
      if (response.ok) {
        console.log("Course with id: " + this.courseIdForDeleteC + " removed successfully");
      }else {
        console.error("Failed to remove Course with id: " + this.courseIdForDeleteC, response.status);
      }
    },


    async getCourse(courseIdForGet) {
      let response = await fetch(`api/course/${courseIdForGet}`, {
        method: "GET",
      });
      if (response.ok) {
        let course = await response.json();
        this.courseNameForGet = course.name;
        console.log("Course with id: " + this.courseIdForGet + " retrieved successfully")
      }else {
        console.error("Failed to retrieve Course with id: " + this.courseIdForGet, response.status);
      }
    },



    async enroll() {
      console.log("studentcourse payload:", JSON.stringify(this.studentcourse));
      let response = await fetch("api/enrollments", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify((this.studentcourse)),
      });
      return response.json();
    },

    async removeEnrollment(studentIdForDeleteSC, courseIdForDeleteSC) {
      // console.log("Deleting enrollment: studentId=" + studentIdForDeleteSC + ", courseId=" + courseIdForDeleteSC)
      // console.log(`/api/enrollments/student/${studentIdForDeleteSC}/course/${courseIdForDeleteSC}`);
      let response = await fetch(`/api/enrollments/${studentIdForDeleteSC}/${courseIdForDeleteSC}`,
          {method: "DELETE",
          }
      );
      if (response.ok) {
        console.log("Enrollment removed successfully");
      } else {
        console.error("Failed to remove enrollment", response.status);
      }

    },
    async fetchCoursesByStudent() {
      let response = await fetch(`/api/enrollments/student/${this.studentIdForSearchByStudent}`);
      if (response.ok) {
        this.courses = await response.json();

      }
      else {
        console.error("Failed to fetch courses");
      }
    },

    async fetchStudentsByCourse() {
      let response = await fetch(`/api/enrollments/course/${this.courseIdForSearchByCourse}`);
      if (response.ok) {
        this.students = await response.json();
      }
      else {
        console.error("Failed to fetch students");
      }
    }


  }
}
</script>