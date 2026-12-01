package com.example.empruntmangement.entities;

public class EmpruntMessage {
    private int empruntId;
    private  int emprunteurId;
    private  int resourceId;
    private String statut;

    public int getEmpruntId() {
        return empruntId;
    }

    public void setEmpruntId(int empruntId) {
        this.empruntId = empruntId;
    }

    public int getEmprunteurId() {
        return emprunteurId;
    }

    public void setEmprunteurId(int emprunteurId) {
        this.emprunteurId = emprunteurId;
    }

    public int getResourceId() {
        return resourceId;
    }

    public void setResourceId(int resourceId) {
        this.resourceId = resourceId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "EmpruntMessage{" +
                "empruntId=" + empruntId +
                ", emprunteurId=" + emprunteurId +
                ", resourceId=" + resourceId +
                ", statut='" + statut + '\'' +
                '}';
    }
}
