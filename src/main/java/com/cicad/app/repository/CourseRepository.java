package com.cicad.app.repository;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.StudentCourse;
import jakarta.persistence.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

@Repository
@Transactional
public class CourseRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Course findById(Integer id) {
        return entityManager.find(Course.class, id);
    }


    public Course get(Integer id) {
        Course course = entityManager.find(Course.class, id);
        if (course == null) {
            throw new EntityNotFoundException("Course with id:" + id + "not found");
        }
        return course;}
    public Course create(Course actualCourse) {
        entityManager.persist(actualCourse);
        return actualCourse;
    }

    public Course update(Integer id, Course actualCourse) {
        Course existingCourse = entityManager.find(Course.class, id);
        if (existingCourse == null) {
            throw new EntityNotFoundException("Course with id:" + id + "not found");
        }
        existingCourse.setName(actualCourse.getName());
        return entityManager.merge(existingCourse) ;
    }

    public boolean delete(Course actualCourse) {
        entityManager.createQuery("delete from StudentCourse sc where sc.course.id = :id")
                .setParameter("id", actualCourse.getId())
                .executeUpdate();
        String jpql = "delete from StudentCourse sc where sc.course.id = :id";
        return entityManager.createQuery(jpql)
                .setParameter("id", actualCourse.getId())
                .executeUpdate() > 0;
    }

    public Collection<Course> getAll() {
        String jpql = "select c from Course c";
        return entityManager.createQuery(jpql, Course.class).getResultList();
    }





    // example
//    public Collection<Course> findByName(String name) {
//        String jpql = "select c from Course c where c.name = :name";
//        TypedQuery<Course> query = entityManager.createQuery(jpql, Course.class);
//        return query.setParameter("name", name)
//                .getResultList();
//    }

}
