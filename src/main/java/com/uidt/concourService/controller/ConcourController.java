package com.uidt.concourService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uidt.concourService.model.Concours;
import com.uidt.concourService.service.ConcourService;

@RestController
@RequestMapping("/concours")
public class ConcourController {
    @Autowired
    private ConcourService service;

    @PostMapping("/add")
    @CrossOrigin(origins = "*")
    public String addNewconcours(@RequestBody Concours concours) {
        return service.saveConcours(concours);
    }

    @GetMapping("/{id}")
    @CrossOrigin(origins = "*")
    public Concours getconcours(@PathVariable("id") int concoursId) {
        return service.getConcours(concoursId);

    }

    @GetMapping("")
    @CrossOrigin(origins = "*")
    public List<Concours> getAllconcours() {
        System.out.println("*********************************test");
        List<Concours> concours = service.getAllConcourss();
        System.out.println(concours.size());
        return concours;
    }

    @PutMapping("/{id}")
    @CrossOrigin(origins = "*")
    public Concours updateconcours(@PathVariable("id") int id, @RequestBody Concours concours) {
        // concours concours = concoursService.getconcours(id);
        System.out.println();
        return service.updateConcours(id, concours);
    }

    @DeleteMapping("/{id}")
    @CrossOrigin(origins = "*")
    public void deleteconcours(@PathVariable("id") int id) {
        service.deleteConcours(id);
    }

}
