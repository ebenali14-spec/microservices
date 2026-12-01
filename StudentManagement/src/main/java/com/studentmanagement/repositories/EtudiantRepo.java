package com.studentmanagement.repositories;

import com.studentmanagement.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface EtudiantRepo extends JpaRepository<Etudiant,Integer> {
    public List<Etudiant> findByNom(String nom);
    public List<Etudiant> findByNomLike(String nom);
    @Query("select e from Etudiant e, Adresse a where e.adresse.ville=?1")
    public List <Etudiant> findByVille(String ville);
    public List<Etudiant> findByDateNaissanceAfter(LocalDate dateNaissance);
    @Query("delete from Etudiant where code=?1")
    public boolean deleteEtudiantById(int code);
}
