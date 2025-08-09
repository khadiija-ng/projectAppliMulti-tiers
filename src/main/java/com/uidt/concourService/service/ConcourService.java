package com.uidt.concourService.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uidt.concourService.model.Concours;
import com.uidt.concourService.repository.ConcourRepository;

@Service
public class ConcourService {
    @Autowired
    private ConcourRepository repository;

    public String saveConcours(Concours concours) {
        repository.save(concours);
        return "Concours ajouté avec succés";
    }

    public List<Concours> getAllConcourss() {
        return repository.findAll();
    }

    public Concours getConcours(int concoursId) {
        return repository.findById(concoursId);
    }

    public Concours updateConcours(int id, Concours concours) {
        Concours concour = repository.findById(id);
        concours.setName(concour.getName());
        concours.setDate_debut(concour.getDate_debut());
        concours.setDate_fin(concour.getDate_fin());
        concours.setDescription(concour.getDescription());
        concours.setEtablissement(concour.getEtablissement());
        concours.setEtat(concour.getEtat());
        concours.setImage(concour.getImage());
        return repository.save(concours);

    }

    public void deleteConcours(int id) {
        Concours concours = repository.findById(id);
        repository.delete(concours);

    }

}
