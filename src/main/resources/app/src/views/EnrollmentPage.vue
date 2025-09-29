<template>

  <div>
    <h1>Enrollment Page</h1>
    <h2>Enrollment</h2>
    <label>Student ID:</label>
    <input v-model="studentcourse.student.id" />
    <label>Course ID:</label>
    <input v-model="studentcourse.course.id" />
    <button style = "background: orange" @click="enroll(studentcourse.student.id, studentcourse.course.id)">Enroll Now!</button>
  </div>
  <div v-if="messageForEnroll" style="color: red; margin-top: 10px;">
    {{ messageForEnroll }}
  </div>
  <div>
    <h2>Remove Enrollment</h2>
    <label>Student ID:</label>
    <input v-model="studentIdForDeleteSC" />
    <label>Course ID:</label>
    <input v-model="courseIdForDeleteSC" />
    <button style = "background: orange" @click="removeEnrollment(studentIdForDeleteSC, courseIdForDeleteSC)">Remove Enrollment</button>
  </div>
  <div v-if="messageForUnEnroll" style="color: red; margin-top: 10px;">
    {{ messageForUnEnroll }}
  </div>


  <div>Note that when enrollment or unenrollment fail, either the course id or the student id doesn't exist.</div>

</template>

<script>
export default {
  name: "EnrollmentPage",

  data() {
    return{
      courseIdForDeleteSC:"",
      studentIdForDeleteSC: "",
      studentIdForEnroll:"",
      courseIdForEnroll:"",
      messageForEnroll:"",
      messageForUnEnroll: "",
      studentcourse: {
        student:{
          id:"",
        },
        course:{
          id:"",
        }
      },
    };
  },
  methods: {
    async enroll() {
      console.log("studentcourse payload:", JSON.stringify(this.studentcourse));
      let response = await fetch("api/enrollments", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify((this.studentcourse)),
      });
      if (response.ok) {
        // Enrollment success
        this.messageForEnroll = "Enrollment successful!";
        console.log("Enrollment successful:");
      }
      else {
        // Enrollment failed
        let errorText = await response.text();
        this.messageForEnroll = `Enrollment failed: ${errorText}`;
        console.error("Enrollment failed:", response.status);
      }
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
        this.messageForUnEnroll = "Enrollment removed successfully";
        console.log("Enrollment removed successfully");
      } else {
        let errorText = await response.text();
        this.messageForUnEnroll = `Failed to remove enrollment:  + ${errorText}`;
        console.error("Failed to remove enrollment", response.status);
      }

    },

  },

}
</script>