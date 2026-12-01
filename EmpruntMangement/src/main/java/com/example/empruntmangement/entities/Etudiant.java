package com.example.empruntmangement.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Etudiant {
    @Id
    private int code;
    private String nom;
    private String prenom;

    @ManyToMany
    @JoinTable(name = "emprunt",
            joinColumns = @JoinColumn(name = "etudiant_id"),
            inverseJoinColumns = @JoinColumn(name = "livre_id"))
   @JsonManagedReference
    private List<LIvre> livres = new ArrayList<>(); // ← ici

    public Etudiant() {}

    public Etudiant(int code, String nom, String prenom) {
        this.code = code;
        this.nom = nom;
        this.prenom = prenom;
        this.livres = new ArrayList<>(); // ← et ici
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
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

    public List<LIvre> getLivres() {
        return livres;
    }

    public void setLivres(List<LIvre> livres) {
        this.livres = livres;
    }
}
