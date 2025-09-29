package com.cicad.app.service;

import com.cicad.app.entities.Program;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.StudentCourse;
import com.cicad.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Collection;

@Service
@Transactional
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

	public Student get(Integer id) {
		// do other stuff
		return studentRepository.get(id);
	}

	public Student create(Student sourceStudent) {
		Student actualStudent = new Student();
		actualStudent.setFirstName(sourceStudent.getFirstName());
		actualStudent.setLastName(sourceStudent.getLastName());
		if (sourceStudent.getDateOfBirth() != null
				&& sourceStudent.getDateOfBirth().isBefore(LocalDate.now())) {
			actualStudent.setDateOfBirth(sourceStudent.getDateOfBirth());
		}
        actualStudent.setGpa(sourceStudent.getGpa());
        actualStudent.setProgram(sourceStudent.getProgram());
		return studentRepository.create(actualStudent);
	}

    public Student update(Integer id, Student updatedStudent) {
        return studentRepository.update(id, updatedStudent);
    }

    public Boolean delete(Integer id) {
        Student student = studentRepository.get(id);
        return studentRepository.delete(student);
    }

    public Collection<Student> getStudentsByProgram(Integer programID) {
        return studentRepository.getStudentsByProgram(programID);
    }

    public Collection<Student> getAll() {
        return studentRepository.getAlStudents();
    }
}