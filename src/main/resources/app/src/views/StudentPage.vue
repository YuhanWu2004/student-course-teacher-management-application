
<template>
  <h1>Student Page</h1>

  <!--  create -->
  <div>
    <h3> Create Student</h3>
    <form @submit.prevent="createStudent">
      <label> First Name:</label>
      <input v-model="student.firstName"  />

      <label> Last Name:</label>
      <input v-model="student.lastName"  />

      <label> Date of Birth:</label>
      <input type="date" v-model="student.dateOfBirth" />

      <label> GPA:</label>
      <input v-model="student.gpa" requred />

    <label> Program: </label>
      <select v-model="student.program.id">
        <option v-for="program in allPrograms" :key="student.program.id" :value="student.program.id">
        {{ program.name }}
        </option>
      </select>
      <button style = "background: aquamarine">Create New Student</button>
    </form>
  </div>


  <!--  delete -->
  <div>
    <h3>Delete Student</h3>
    <label>Student ID:</label>
    <input v-model="studentIdForDeleteS" />
    <button style = "background: aquamarine" @click="deleteStudent(studentIdForDeleteS)">Delete Student</button>
  </div>


  <!--  Get & Update-->
  <div>
    <h3>Get Student</h3>
    <label> Student ID:</label>
    <input v-model="studentIdForGet" />
    <label> First Name :</label>
    <input v-model="firstNameGet" />
    <label> Last Name:</label>
    <input v-model="lastNameGet" />
    <label> Date Of Birth:</label>
    <input type="date" v-model="dateOfBirthGet" />
    <label> GPA:</label>
    <input v-model="gpaGet" />
    <label> Program: </label>
    <select v-model="student.program.id">
      <option v-for="program in allPrograms" :key="student.program.id" :value="student.program.id">
        {{ program.name }}
      </option>
    </select>
    <button style = "background: aquamarine" @click="getStudent(studentIdForGet)">Retrieve Student</button>
    <button style = "background: aquamarine" @click="updateStudent(studentIdForGet)">Update Student</button>
  </div>
  <div v-if="errorMessage" style="color: red; margin-top: 10px;">
    {{ errorMessage }}
  </div>


  <div>
    <h3>Get all the courses the student has enrolled in:</h3>
    <label>Student ID:</label>
    <input v-model="studentIdForSearchByStudent" />
    <button style = "background: aquamarine" @click="fetchCoursesByStudent(studentIdForSearchByStudent)">Get Courses</button>
  </div>
  <h4>GPA: {{gpaGet}} </h4>

  <!-- Course Taken Table -->
  <div v-if="coursesTakenByStudent.length > 0">
    <table>
      <thead>
      <tr>
        <th>ID</th>
        <th>Course Name</th>
      </tr>
      </thead>
      <tbody>
      <tr v-for="course in coursesTakenByStudent" :key="course.id">
        <td>{{ course.id }}</td>
        <td>{{ course.name }}</td>
      </tr>
      </tbody>
    </table>
  </div>

  <!-- Student Table -->
  <div class="table-container">
    <h2>Students</h2>
    <table>
      <thead>
      <tr>
        <th>ID</th>
        <th>First Name</th>
        <th>Last Name</th>
        <th>Program</th>
        <th>GPA</th>
        <th>Courses</th>


      </tr>
      </thead>
      <tbody>
      <tr v-for="student in allStudents" :key="student.id">
        <td>{{ student.id }}</td>
        <td>{{ student.firstName }}</td>
        <td>{{ student.lastName }}</td>
        <td>{{ student.program }}</td>
        <td>{{ student.gpa }}</td>

        <td>
          <button style = "background: aquamarine" @click="fetchCoursesByStudent(student.id)">
            View Courses
          </button>
        </td>
      </tr>
      </tbody>
    </table>
  </div>




</template>

<script>
export default {
  name: "StudentPage",

  data() {
    return {
      studentIdForUpdate: "",
      studentIdForDeleteS: "",
      studentIdForGet: "",
      firstNameGet: "",
      lastNameGet: "",
      dateOfBirthGet: "",
      gpaGet:"",
      programIdGet:"",


      courseIdForDeleteSC:"",
      studentIdForDeleteSC: "",

      coursesTakenByStudent:[{
        name:"",
      }],

      errorMessage: "",

      studentIdForSearchByStudent:"",

      allPrograms: [],
      allStudents: [],
      course: {
        name:""
      },
      student: {
        firstName: "",
        lastName: "",
        dateOfBirth: "",
        gpa: "",
        program: {
          id: ""
        },
      },
    }
  },
  created() { this.getAllStudents();},
  methods: {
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
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          id: studentIdForUpdate,
          firstName: this.firstNameGet,
          lastName: this.lastNameGet,
          dateOfBirth: this.dateOfBirthGet,
          gpa:this.gpaGet,
          programId: this.programIdGet,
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
      });
      if (response.ok) {
        let student = await response.json();
        this.firstNameGet = student.firstName;
        this.lastNameGet = student.lastName;
        this.gpaGet = student.gpa;
        if (student.dateOfBirth) {
          this.dateOfBirthGet = student.dateOfBirth.split("T")[0];
        }
        console.log("Student with id: " + this.studentIdForGet + " retrieved successfully");
        return student;
      } else if (response.status === 500 ){
        this.errorMessage = "Student with id: " + this.studentIdForGet + "does not exist.";
      }else {
        console.error("Failed to get Student with id: " + this.studentIdForGet, response.status);
      }
    },

    async getStudentsByProgramId(programId) {
      let response = await fetch(`api/student/by-program/${programId}`, {
        method: "GET",
      });
      this.studentsInProgram = await response.json();

    },
    async fetchCoursesByStudent(studentIdForSearchByStudent) {
      this.studentIdForSearchByStudent = studentIdForSearchByStudent;
      console.log("Called fetchCoursesByStudent on id: " + studentIdForSearchByStudent);
      let response = await fetch(`/api/enrollments/student/${studentIdForSearchByStudent}`);
      if (response.ok) {
        this.coursesTakenByStudent = await response.json();
        let second_response = await this.getStudent(studentIdForSearchByStudent);
        if (!second_response.ok) {
          console.error("Failed to retrieve the student object!")
        }
      }
      else {
        console.error("Failed to fetch courses");
      }
    },

    async getAllStudents() {
      let response = await fetch(`api/student/getAll`,{
        method: "GET",
      } );
      this.allStudents = await response.json();
  },

    async getAllPrograms() {
      let response = await fetch(`api/program/getAll`, {
        method: "GET",
      });
      this.allPrograms = await response.json();
    },
  },
  mounted() {
    this.getAllPrograms();
  },
};
</script>


<style scoped>
table {
  border-collapse: collapse;
  margin-top: 20px;
  width: 100%;
}
th, td {
  padding: 8px 12px;
  border: 1px solid #ccc;
}
th {
  background-color: #f5f5f5;
}
</style>


