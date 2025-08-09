package com.uidt.concourService.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uidt.concourService.model.Etablissement;
import com.uidt.concourService.repository.EtablissementRepository;

@Service
public class EtablissementService {
    @Autowired
    private EtablissementRepository repository;

    public String saveEtablissement(Etablissement etablissement) {
        repository.save(etablissement);
        return "etablissement ajouté avec succés";
    }

    public List<Etablissement> getAlletablissements() {
        return repository.findAll();
    }

    public Etablissement getEtablissement(int etablissementId) {
        return repository.findById(etablissementId);
    }

    public Etablissement updateEtablissement(int id, Etablissement etablissements) {
        Etablissement etablissement = repository.findById(id);
        etablissement.setLibelle(etablissements.getLibelle());
        etablissement.setLogo(etablissements.getLogo());
        etablissement.setSigle(etablissements.getSigle());
        etablissement.setAddress(etablissements.getAddress());
        return repository.save(etablissement);

    }

    public void deleteEtablissement(int id) {
        Etablissement etablissement = repository.findById(id);
        repository.delete(etablissement);

    }

}
