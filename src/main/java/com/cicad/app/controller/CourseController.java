package com.cicad.app.controller;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.Program;
import com.cicad.app.service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("api/course")
public class CourseController   {

    @Autowired
    private CourseService courseService;

    @RequestMapping(value = "/{id}",method = RequestMethod.GET)
    public Object get(@PathVariable Integer id) {
        return courseService.getCourseById(id);
    }


    @RequestMapping(method = RequestMethod.POST)
    public Object post(@RequestBody Course course){
        return courseService.createCourse(course);}

    @PutMapping(value="/{id}")
    public Object update(@PathVariable Integer id, @RequestBody Course course){
        return courseService.updateCourse(id, course);
    }

    @DeleteMapping(value = "/{id}")
    public Object delete(@PathVariable Integer id){
        System.out.println("Attempting to delete course with id: " + id);
        return courseService.deleteCourse(id);

    }

    @RequestMapping(value="/getAll",  method = RequestMethod.GET)
    public Collection<Course> getAll() {
        return courseService.getAll();
    }


}
