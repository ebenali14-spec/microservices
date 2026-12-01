package com.example.empruntmangement.repositories;

import com.example.empruntmangement.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantRepo  extends JpaRepository<Etudiant,Integer> {
}
