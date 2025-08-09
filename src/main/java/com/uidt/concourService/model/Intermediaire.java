package com.uidt.concourService.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class Intermediaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "inscription_concour_id")
    private InscriptionConcours inscriptionConcours;

    @ManyToOne
    @JoinColumn(name = "media_id")
    private Media media;

}
