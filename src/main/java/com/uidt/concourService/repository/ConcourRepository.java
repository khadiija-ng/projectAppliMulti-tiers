package com.uidt.concourService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uidt.concourService.model.Concours;

public interface ConcourRepository extends JpaRepository<Concours, Integer>{
     Concours findById(int id);

}
