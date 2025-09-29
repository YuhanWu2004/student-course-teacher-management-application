package com.cicad.app.service;

import com.cicad.app.entities.Program;
import com.cicad.app.repository.ProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

@Service
@Transactional
public class ProgramService {
    @Autowired
    private ProgramRepository programRepository;

    public Program findById(Integer id){
        return programRepository.get(id);
    }

    public Program create(Program sourceProgram){
        Program newProgram = new Program();
        newProgram.setName(sourceProgram.getName());
        return programRepository.create(sourceProgram);
    }

    public Program update(Integer id, Program updatedProrgam){
        return programRepository.update(id, updatedProrgam);
    }

    public boolean delete(Integer id){
        Program program = programRepository.get(id);
        return programRepository.delete(program);
    }

    public Collection<Program> getAll(){
        return programRepository.getAll();
    }


}
