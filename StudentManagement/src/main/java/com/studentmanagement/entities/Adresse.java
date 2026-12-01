package com.studentmanagement.entities;

import jakarta.persistence.*;

@Entity
public class Adresse {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int code;
    private int numAppart;
    @Column(length = 50)
    private String rue;
    @Column(length = 30)
    private String ville;
    @Column(length = 4)
    private String codePostal;
    @OneToOne(mappedBy = "adresse")
    private Etudiant etudiant;

    public Adresse(int numAppart, String rue, String ville, String codePostal) {
        this.numAppart = numAppart;
        this.rue = rue;
        this.ville = ville;
        this.codePostal = codePostal;
    }

    public Adresse() {
    }

    public int getCode() {
        return code;
    }

    public int getNumAppart() {
        return numAppart;
    }

    public String getRue() {
        return rue;
    }

    public String getVille() {
        return ville;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setNumAppart(int numAppart) {
        this.numAppart = numAppart;
    }

    public void setRue(String rue) {
        this.rue = rue;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    @Override
    public String toString() {
        return "Adresse{" +
                "code=" + code +
                ", numAppart=" + numAppart +
                ", rue='" + rue + '\'' +
                ", ville='" + ville + '\'' +
                ", codePostal='" + codePostal + '\'' +
                '}';
    }
}
