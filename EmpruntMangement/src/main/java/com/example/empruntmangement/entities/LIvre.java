package com.example.empruntmangement.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class LIvre {
    @Id
    private int code;
    private String titre;
    private String etat;

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public List<Etudiant> getEtudiants() {
        return etudiants;
    }

    public void setEtudiants(List<Etudiant> etudiants) {
        this.etudiants = etudiants;
    }

    private String isbn;
    @ManyToMany(mappedBy = "livres")
    @JsonBackReference
    private List<Etudiant> etudiants;
    public LIvre() {}

    public LIvre(int code,String etat, String titre, String isbn) {
        this.code = code;
        this.etat=etat;
        this.titre = titre;
        this.isbn = isbn;
    }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}

