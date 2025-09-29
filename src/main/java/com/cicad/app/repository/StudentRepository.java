package com.cicad.app.repository;

import com.cicad.app.entities.Program;
import com.cicad.app.entities.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

@Repository
@Transactional
public class StudentRepository {

	@PersistenceContext
	private EntityManager entityManager;

	public Student get(Integer id) {
        Student student = entityManager.find(Student.class, id);
        if (student == null) {
            throw new EntityNotFoundException("Student with id: " + id + " not found");
        }
        return student;
    }

	public Student create(Student actualStudent) {
		entityManager.persist(actualStudent);
		return actualStudent;
	}

    public Student update(Integer id, Student updatedStudent) {
        Student existing = entityManager.find(Student.class, id);
        if (existing == null) {
            throw new EntityNotFoundException("Student with id: " + id + " not found");
        }
        existing.setFirstName(updatedStudent.getFirstName());
        existing.setLastName(updatedStudent.getLastName());
        existing.setDateOfBirth(updatedStudent.getDateOfBirth());

        return entityManager.merge(existing);
    }


    public boolean delete(Student actualStudent) {
        entityManager.createQuery("delete from StudentCourse sc where sc.student.id=:id")
                .setParameter("id", actualStudent.getId())
                .executeUpdate();
        String jpql = "delete from Student s where s.id = :id";
        return entityManager.createQuery(jpql)
                .setParameter("id", actualStudent.getId())
                .executeUpdate() > 0;
    }
    public Collection<Student> getStudentsByProgram(Integer programId) {
        String jpql = "select s from Student s where s.program.id=:programId";
        TypedQuery<Student> query = entityManager.createQuery(jpql, Student.class);
        return query.setParameter("programId", programId).getResultList();
    }


    public Collection<Student> getAlStudents() {
        String jpql = "select s from Student s ";
        return entityManager.createQuery(jpql, Student.class).getResultList();
    }



}
