package com.cicad.app.controller;

import com.cicad.app.entities.Student;
import com.cicad.app.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("api/student")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@RequestMapping(value = "/{id}", method = RequestMethod.GET)
	public Object get(@PathVariable Integer id) {
		return studentService.get(id);
	}

	@RequestMapping(method = RequestMethod.POST)
	public Object create(@RequestBody Student sourceStudent) {
		return studentService.create(sourceStudent);
	}

    @PutMapping(value="/{id}")
    public Object update(@PathVariable Integer id, @RequestBody Student updatedStudent) {
        return studentService.update(id,  updatedStudent);}

    @DeleteMapping(value = "/{id}")
    public Object delete(@PathVariable Integer id) {
        System.out.println("Attempting to delete student with id: " + id );
        return studentService.delete(id);
    }

    @RequestMapping(value="/by-program/{programId}", method = RequestMethod.GET)
    public Collection<Student> getStudentsByProgram(@PathVariable Integer programId) {
        return studentService.getStudentsByProgram(programId);
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET)
    public Collection<Student> getAllStudents() {
        return studentService.getAll();
    }

//    @GetMapping("/students")
//    public Collection<Student> getStudents(
//            @RequestParam(required = false) String first_name,
//            @RequestParam(required = false) String last_name,
//            @RequestParam(required = false) String gpa,
//            @RequestParam(required = false) String program
//    ) {
//        return studentService.getFilteredStudents(program, minGpa, maxGpa, name);
//    }

}
