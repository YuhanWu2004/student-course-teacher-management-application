package com.cicad.app.controller;
import com.cicad.app.entities.Program;
import com.cicad.app.service.ProgramService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;




@RestController
@RequestMapping("/api/program")
public class ProgramController {

    @Autowired
    private ProgramService programService;

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Object getProgramById(@PathVariable Integer id) {return programService.findById(id);}

    @RequestMapping(method = RequestMethod.POST)
    public Object create(@RequestBody Program program) {return programService.create(program);}

    @PutMapping(value="/{id}")
    public Object update(@PathVariable Integer id, @RequestBody Program program) {
        return programService.update(id, program);
    }

    @DeleteMapping(value = "/{id}")
    public Object delete(@PathVariable Integer id) {
        System.out.println("Attemping to delete program with id: " + id);
        return programService.delete(id);
    }

    @RequestMapping(value="/getAll",  method = RequestMethod.GET)
    public Collection<Program> getAll() {
        return programService.getAll();
    }

}
