package com.example.empruntmangement.entities;

public class EmpruntDTO {
    private int etudiantCode;
    private String etudiantNom;
    private String etudiantPrenom;
    private int livreCode;
    private String livreTitre;
    private String livreIsbn;
    private String livreEtat;
    private String statut;

    public String getStatut() {
        return statut;
    }

    @Override
    public String toString() {
        return "EmpruntDTO{" +
                "etudiantCode=" + etudiantCode +
                ", etudiantNom='" + etudiantNom + '\'' +
                ", etudiantPrenom='" + etudiantPrenom + '\'' +
                ", livreCode=" + livreCode +
                ", livreTitre='" + livreTitre + '\'' +
                ", livreIsbn='" + livreIsbn + '\'' +
                ", livreEtat='" + livreEtat + '\'' +
                ", statut='" + statut + '\'' +
                '}';
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public EmpruntDTO() {}

    public int getEtudiantCode() { return etudiantCode; }
    public void setEtudiantCode(int etudiantCode) { this.etudiantCode = etudiantCode; }
    public String getEtudiantNom() { return etudiantNom; }
    public void setEtudiantNom(String etudiantNom) { this.etudiantNom = etudiantNom; }
    public String getEtudiantPrenom() { return etudiantPrenom; }
    public void setEtudiantPrenom(String etudiantPrenom) { this.etudiantPrenom = etudiantPrenom; }
    public int getLivreCode() { return livreCode; }
    public void setLivreCode(int livreCode) { this.livreCode = livreCode; }
    public String getLivreTitre() { return livreTitre; }
    public void setLivreTitre(String livreTitre) { this.livreTitre = livreTitre; }
    public String getLivreIsbn() { return livreIsbn; }
    public void setLivreIsbn(String livreIsbn) { this.livreIsbn = livreIsbn; }
    public String getLivreEtat() { return livreEtat; }
    public void setLivreEtat(String livreEtat) { this.livreEtat = livreEtat; }
}
