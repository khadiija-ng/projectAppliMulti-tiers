package com.uidt.concourService.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uidt.concourService.model.Etablissement;
import com.uidt.concourService.service.EtablissementService;

@RestController
@RequestMapping("/etablissement")
public class EtablissementController {
    @Autowired
    private EtablissementService service;

    @PostMapping("/add")
    @CrossOrigin(origins = "*")
    public ResponseEntity<Map<String, String>> addNewetablissement(@RequestBody Etablissement etablissement) {
        service.saveEtablissement(etablissement);
        Map<String, String> response = new HashMap<>();
        response.put("message", "etablissement ajouter avec succes");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @CrossOrigin(origins = "*")
    public Etablissement getEtablissement(@PathVariable("id") int etablissementId) {
        return service.getEtablissement(etablissementId);

    }

    @GetMapping("/all")
    @CrossOrigin(origins = "*")
    public List<Etablissement> getAlletablissement() {
        System.out.println("*********************************test");
        List<Etablissement> etablissements = service.getAlletablissements();
        System.out.println(etablissements.size());
        return etablissements;
    }

    @PutMapping("/{id}")
    @CrossOrigin(origins = "*")
    public Etablissement updateetablissement(@PathVariable("id") int id, @RequestBody Etablissement etablissement) {
        // etablissement etablissement = etablissementService.getetablissement(id);
        System.out.println();
        return service.updateEtablissement(id, etablissement);
    }

    @DeleteMapping("/{id}")
    @CrossOrigin(origins = "*")
    public void deleteetablissement(@PathVariable("id") int id) {
        service.deleteEtablissement(id);
    }
}
