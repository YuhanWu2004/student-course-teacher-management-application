package com.cicad.app.repository;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.StudentCourse;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
@Repository
@Transactional
public class StudentCourseRepository {

    @PersistenceContext
    private EntityManager entityManager;


    public StudentCourse save(StudentCourse actualStudentCourse) {
        if (actualStudentCourse.getId() == null) {
            entityManager.persist(actualStudentCourse);
            return actualStudentCourse;}
        else {
            return entityManager.merge(actualStudentCourse);}       }

    public StudentCourse get(Integer id) {return entityManager.find(StudentCourse.class, id);}

    public Collection<StudentCourse> findByStudent(Student student) {
        String jpql = "select sc from StudentCourse sc where sc.student = :student";
        TypedQuery<StudentCourse> query = entityManager.createQuery(jpql, StudentCourse.class);
        return query.setParameter("student", student)
                .getResultList();
    }

    public Collection<StudentCourse> findByCourse(Course course) {
        String jpql = "select sc from StudentCourse sc where sc.course = :course";
        TypedQuery<StudentCourse> query = entityManager.createQuery(jpql, StudentCourse.class);
        return query.setParameter("course", course)
                .getResultList();

    }


    public boolean existByStudentAndCourse(Student student, Course course) {
        String jpql = "select sc from StudentCourse  sc WHERE sc.student = :student AND sc.course = :course";
        TypedQuery<StudentCourse> query = entityManager.createQuery(jpql, StudentCourse.class);

        List<StudentCourse> studentCourseList = query.setParameter("student", student).setParameter("course", course).getResultList();
        return !studentCourseList.isEmpty();
    }

    public boolean deleteByStudentAndCourse(Student student, Course course) {
        String jpql = "delete from StudentCourse sc where sc.student = :student AND sc.course = :course";
        return entityManager.createQuery(jpql)
                .setParameter("student", student)
                .setParameter("course", course)
                .executeUpdate() > 0;
    }

}
