package com.cicad.app.repository;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.Program;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

@Repository
@Transactional
public class ProgramRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Program get(Integer id) {
        Program program = entityManager.find(Program.class, id);
        if(program == null){
            throw new EntityNotFoundException("Program not found");
        }
        return program;
    }
    public Program create(Program actualProgram) {
        entityManager.persist(actualProgram);
        return actualProgram;
    }
    public Program update(Integer id, Program program) {
        Program existing = entityManager.find(Program.class, id);
        if(existing == null){
            throw new EntityNotFoundException("Program with id: " + id + " not found");
        }
        existing.setName(program.getName());
        return entityManager.merge(existing);
    }

    public Boolean delete(Program program) {
        String jpql = "delete from Program p where p.id = :id";
        return entityManager.createQuery(jpql).setParameter("id", program.getId()).executeUpdate() > 0;
    }

    public Collection<Program> getAll() {
        String jpql = "select p from Program p";
        return entityManager.createQuery(jpql, Program.class).getResultList();
    }
}
