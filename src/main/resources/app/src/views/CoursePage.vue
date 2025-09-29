<template>
<!--  <div>-->
<!--    <h2>Course Page</h2>-->
<!--    <h3>Get all students who are taking this course:</h3>-->
<!--    <label>Course ID:</label>-->
<!--    <input v-model="courseIdForSearchByCourse" />-->
<!--    <button @click="fetchStudentsByCourse">Get Students</button>-->
<!--  </div>-->
  <h1>Course Page</h1>
  <div>
    <h3>Create Course</h3>
    <form @submit.prevent="createCourse">
      <label>Course Name:</label>
      <input v-model="course.name" />
      <button style = "background: deepskyblue" @click="createCourse">Create New Course</button>
    </form>
  </div>

  <div>
    <h3>Delete Course</h3>
    <label>Course ID:</label>
    <input v-model="courseIdForDeleteC" />
    <button style = "background: deepskyblue" @click="deleteCourse(courseIdForDeleteC)">Delete Course</button>
  </div>

  <div>
    <h3>Get Course</h3>
    <label>Course ID:</label>
    <input v-model="courseIdForGet" />
    <label>Course Name:</label>
    <input v-model="courseNameForGet" />
    <button style = "background: deepskyblue" @click="getCourse(courseIdForGet)">Retrieve Course</button>
    <button style = "background: deepskyblue" @click="updateCourse(courseIdForGet)">Update Course</button>
  </div>

  <!-- Student Table -->
  <div class="table-container">
    <h3>Get all the student has enrolled in this course:</h3>
    <label>Course ID:</label>
    <input v-model="courseIdForSearchStudents" />
    <button style = "background: deepskyblue" @click="fetchStudentsByCourse(courseIdForSearchStudents)">Get Students</button>

    <table>
      <thead>
      <tr>
        <th>ID</th>
        <th>First Name</th>
        <th>Last Name</th>
        <th>Program</th>
        <th>GPA</th>

      </tr>
      </thead>
      <tbody>
      <tr v-for="student in students" :key="student.id">
        <td>{{ student.id }}</td>
        <td>{{ student.firstName }}</td>
        <td>{{ student.lastName }}</td>
        <td>{{ student.program }}</td>
        <td>{{ student.gpa }}</td>
      </tr>
      </tbody>
    </table>
  </div>


  <!-- Courses Table -->
  <div class="table-container">
    <h2>Courses</h2>
    <table>
      <thead>
      <tr>
        <th>Code</th>
        <th>Name</th>
        <th>Credits</th>
      </tr>
      </thead>
      <tbody>
      <tr v-for="course in courses" :key="course.id">
        <td>{{ course.id }}</td>
        <td>{{ course.name }}</td>
        <td>
          <button style = "background: deepskyblue" @click="fetchStudentsByCourse(course.id)">
            View Students
          </button>
        </td>
      </tr>
      </tbody>
    </table>
  </div>








</template>
<script>
export default {
  name: "CoursePage",

  data() {
    return {
      course:{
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
      courseIdForSearchByCourse:"",
      courseIdForDeleteSC:"",
      courseIdForEnroll:"",
      courseIdForDeleteC:"",
      courseIdForUpdate:"",
      courseIdForGet:"",
      courseNameForGet:"",
      courseIdForSearchStudents: "",
      courses: [],
      students: [],
    };
  },
  created() { this.getAllCourse();},
  methods: {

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


    async getAllCourse() {
      console.log("Getting all the courses");
      let response = await fetch(`api/course/getAll`, {
        method: "GET",
      });
      if (response.ok) {
        console.log("Getting all the courses");

        this.courses = await response.json();
      }else {
        console.error("Failed to retrieve all Course offerings");
      }
    },

    async fetchStudentsByCourse(courseId) {
      this.courseIdForSearchStudents = courseId;
      let response = await fetch(`/api/enrollments/course/${courseId}`);
      if (response.ok) {
        this.students = await response.json();
      }
      else {
        console.error("Failed to fetch students");
      }
    }

  },
}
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