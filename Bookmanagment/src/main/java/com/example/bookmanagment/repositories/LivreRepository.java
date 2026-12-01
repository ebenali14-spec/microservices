package com.example.bookmanagment.repositories;


import com.example.bookmanagment.entities.Livre;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LivreRepository extends JpaRepository<Livre,Integer> {
    List<Livre> findByTitre(String titre);
    Livre findByIsbn(String isbn);
    List<Livre> findByNbCopiesLessThan(int nbCopies);
    @Query(value = "SELECT * FROM livre ORDER BY auteur_livre", nativeQuery = true)
    List<Livre> livresParAuteur();
    List<Livre> findByEtatLivre_Code(int etatCode);
}
