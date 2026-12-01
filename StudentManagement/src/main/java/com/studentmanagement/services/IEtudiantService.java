package com.studentmanagement.services;

import com.studentmanagement.entities.Etudiant;

import java.util.List;

public interface IEtudiantService {
    public Etudiant addEtudiant(Etudiant etudiant);
    public List<Etudiant> selectAll();
    public Etudiant getById(int id);
    public Etudiant updateEtudiant(Etudiant etudiant,int id);
    public List<Etudiant> getByLastName(String nom);
    public boolean deleteById(int id);
    public List<Etudiant> getByVille(String ville);
}
