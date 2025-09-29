package com.cicad.app.controller;
import com.cicad.app.entities.Course;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.StudentCourse;
import com.cicad.app.service.StudentCourseService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;


@RestController
@RequestMapping("/api/enrollments")
public class StudentCourseController {

    @Autowired
    private StudentCourseService studentcourseService;


    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Object get(@PathVariable Integer id) {
        return studentcourseService.get(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    public Object create(@RequestBody StudentCourse sourcestudentCourse) {
        return studentcourseService
                .enrollstudent(sourcestudentCourse.getStudent().getId(),
                        sourcestudentCourse.getCourse().getId());
    }

    @RequestMapping(value = "/student/{studentID}", method = RequestMethod.GET)
    public Collection<Course> getCourseByStudent(@PathVariable Integer studentID) {
        return studentcourseService.getEnrollmentByStudent(studentID);
    }

    @RequestMapping(value = "/course/{courseID}", method = RequestMethod.GET)
    public Collection<Student> getStudentByCourseID(@PathVariable Integer courseID) {
        return studentcourseService.getEnrollmentByCourse(courseID);
    }

    @DeleteMapping(value = "/{studentId}/{courseId}")
    public Boolean delete(@PathVariable Integer studentId,@PathVariable Integer courseId) {
        System.out.println("Attempting to delete enrollment for studentId=" + studentId + ", courseId=" + courseId);
        return studentcourseService.unenrollstudent(studentId,  courseId);
    }


}
