package com.springmvcproject.todoApplication.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "localsurveillers")
public class LocalSurveiller {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column( nullable = false, length = 50)
    String departement;
    @Column( nullable = false, length = 50)
    String commune;

    String spi;
    String nom;
    String prenom;
    String date_de_decision;

    public LocalSurveiller() {
    }

    public LocalSurveiller(Long id, String departement, String commune, String spi, String nom, String prenom, String date_de_decision) {
        this.id = id;
        this.departement = departement;
        this.commune = commune;
        this.spi = spi;
        this.nom = nom;
        this.prenom = prenom;
        this.date_de_decision = date_de_decision;
    }

    public LocalSurveiller(String departement, String commune, String spi, String nom, String prenom, String date_de_decision) {
        this.departement = departement;
        this.commune = commune;
        this.spi = spi;
        this.nom = nom;
        this.prenom = prenom;
        this.date_de_decision = date_de_decision;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public String getCommune() {
        return commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
    }

    public String getSpi() {
        return spi;
    }

    public void setSpi(String spi) {
        this.spi = spi;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getDate_de_decision() {
        return date_de_decision;
    }

    public void setDate_de_decision(String date_de_decision) {
        this.date_de_decision = date_de_decision;
    }
}
