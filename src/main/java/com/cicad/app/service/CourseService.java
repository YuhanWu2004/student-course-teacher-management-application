package com.cicad.app.service;

import com.cicad.app.entities.Course;
import com.cicad.app.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Collection;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public Course getCourseById(Integer id) {
        // do other stuff
        return courseRepository.get(id);
    }

    public Course createCourse(Course sourceCourse) {
        Course actualCourse = new Course();
        if (sourceCourse.getName() != null) {
            actualCourse.setName(sourceCourse.getName());
        }
        return courseRepository.create(actualCourse);
    }

    public Course updateCourse(Integer id, Course updatedCourse) {
        return courseRepository.update(id, updatedCourse);
    }

    public Boolean deleteCourse(Integer id) {
        Course course = courseRepository.get(id);
        return courseRepository.delete(course);
    }

    public Collection<Course> getAll() {
        return courseRepository.getAll();
    }

}
