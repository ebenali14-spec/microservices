package com.example.bookmanagment.entities;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;
@Entity
public class Livre {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int code;
    private String isbn;
    @Column(name = "titre_livre") private String titre;
    @Column(name = "auteur_livre", length = 50) private String auteur;
    private Date datePublication;
    private int nbCopies;

    @ManyToOne
    @JoinColumn(name = "etat_id")
    private EtatLivre etatLivre;


    public Livre() {}

    public Livre(EtatLivre etatLivre, String isbn, String titre, String auteur, Date datePublication, int nbCopies) {
        this.etatLivre = etatLivre;
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.datePublication = datePublication;
        this.nbCopies = nbCopies;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public Date getDatePublication() {
        return datePublication;
    }

    public void setDatePublication(Date datePublication) {
        this.datePublication = datePublication;
    }

    public int getNbCopies() {
        return nbCopies;
    }

    public void setNbCopies(int nbCopies) {
        this.nbCopies = nbCopies;
    }

    public EtatLivre getEtatLivre() {
        return etatLivre;
    }

    public void setEtatLivre(EtatLivre etatLivre) {
        this.etatLivre = etatLivre;
    }

    @Override
    public String toString() {
        return "Livre: " + titre + " [ISBN: " + isbn + "] - Etat: " + etatLivre;
    }
}