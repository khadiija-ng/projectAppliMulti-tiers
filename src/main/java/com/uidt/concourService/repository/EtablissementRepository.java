package com.uidt.concourService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uidt.concourService.model.Etablissement;

public interface EtablissementRepository extends JpaRepository<Etablissement, Integer>{
 Etablissement findById(int id);
}
