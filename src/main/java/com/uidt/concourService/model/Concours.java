package com.uidt.concourService.model;



import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Concours {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int concoursId;
    private String name;
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    @Column(name = "date_debut")
    private Date date_debut;
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    @Column(name = "date_fin")
    private Date date_fin;
    private int etat;
    @ManyToOne
    @JoinColumn(name = "etablissementId")
    private Etablissement etablissement;
    private String image;
    private String description;


}
