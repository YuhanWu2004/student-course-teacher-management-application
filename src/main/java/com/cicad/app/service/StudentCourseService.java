package com.cicad.app.service;
import com.cicad.app.entities.Course;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.StudentCourse;
import com.cicad.app.repository.CourseRepository;
import com.cicad.app.repository.StudentCourseRepository;
import com.cicad.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

@Service
@Transactional
public class StudentCourseService {

    private StudentCourseRepository studentCourseRepository;
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    public StudentCourseService(StudentRepository studentRepository, CourseRepository courseRepository, StudentCourseRepository studentCourseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studentCourseRepository = studentCourseRepository;
    }

    public StudentCourse get(Integer id) {
        return studentCourseRepository.get(id);
    }

    public StudentCourse enrollstudent(Integer studentID, Integer courseID) {
        Student student = studentRepository.get(studentID);
        Course course = courseRepository.get(courseID);
        if (studentCourseRepository.existByStudentAndCourse(student, course)) {
            throw new IllegalStateException(("Student has already enrolled with the course already exist"));
        }
        StudentCourse enrollment = new StudentCourse();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        return studentCourseRepository.save(enrollment);
    }

    public Boolean unenrollstudent(Integer studentID, Integer courseID) {
        Student student = studentRepository.get(studentID);
        Course course = courseRepository.get(courseID);

        if (student == null || course == null) {
            System.out.println("Student or Course not found for unenrollment: student=" + studentID + ", course=" + courseID);
            return false; // avoid NPE
        }

        if (studentCourseRepository.existByStudentAndCourse(student, course)) {
            studentCourseRepository.deleteByStudentAndCourse(student, course);
            return true;
        }
        else {
            System.out.println("Enrollment does not exist: student=" + studentID + ", course=" + courseID);
            return false;
        }
    }

    public boolean isEnrolled(Integer studentID, Integer courseID) {
        Student student = studentRepository.get(studentID);
        Course course = courseRepository.get(courseID);
        return studentCourseRepository.existByStudentAndCourse(student, course);
    }

    public Collection<Student> getEnrollmentByCourse(Integer  courseID) {
        Course course = courseRepository.get(courseID);
        if (course == null) {
            throw new IllegalArgumentException("Course not found with ID: " + courseID);
        }

        Collection<StudentCourse> enrollments = studentCourseRepository.findByCourse(course);
        return enrollments.stream()
                .map(StudentCourse::getStudent)
                .toList();
    }

    public Collection<Course> getEnrollmentByStudent(Integer studentID) {
        Student student = studentRepository.get(studentID);
        if (student == null) {
            throw new IllegalArgumentException("Student not found with ID: " + studentID);
        }

        Collection<StudentCourse> enrollments = studentCourseRepository.findByStudent(student);

        return enrollments.stream()
                .map(StudentCourse::getCourse)  // extract course
                .toList();
    }



}
