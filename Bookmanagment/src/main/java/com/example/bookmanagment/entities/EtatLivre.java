package com.example.bookmanagment.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class EtatLivre {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int code;
    private Boolean disponible;
    private Boolean emprunte;

    @OneToMany(mappedBy = "etatLivre")
    private List<Livre> livres;

    public EtatLivre() {} // Obligatoire

    public EtatLivre(boolean disponible, boolean emprunte) {
        this.disponible = disponible;
        this.emprunte = emprunte;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }


    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Boolean getEmprunte() {
        return emprunte;
    }

    public void setEmprunte(Boolean emprunte) {
        this.emprunte = emprunte;
    }

    public List<Livre> getLivres() {
        return livres;
    }

    public void setLivres(List<Livre> livres) {
        this.livres = livres;
    }

    @Override
    public String toString() {
        return "[Disponible: " + disponible + ", Emprunté: " + emprunte + "]";
    }
}