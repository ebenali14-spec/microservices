package com.studentmanagement.entities;

import com.studentmanagement.entities.Adresse;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int code;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "idAdresse")
    private Adresse adresse;

    public Etudiant(String nom, String prenom, LocalDate dateNaissance, Adresse adresse) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.adresse = adresse;
    }

    public Etudiant() {

    }

    public int getCode(){return code;}

    public void setCode(int code){this.code=code;}

    public String getNom(){return nom;}

    public void setNom(String nom){this.nom=nom;}

    public LocalDate getDateNaissance(){return dateNaissance;}

    public void setDateNaissance(LocalDate dateNaissance){this.dateNaissance=dateNaissance;}


    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "code=" + code +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", dateNaissance=" + dateNaissance +
                ", adresse=" + adresse +
                '}';
    }
}
