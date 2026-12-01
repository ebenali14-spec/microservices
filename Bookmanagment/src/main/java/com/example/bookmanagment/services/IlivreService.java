package com.example.bookmanagment.services;

import com.example.bookmanagment.entities.Livre;
import java.util.List;
import com.example.bookmanagment.entities.Livre;

import java.util.List;
import java.util.Optional;

public interface IlivreService {
    Livre saveLivre(Livre livre);

    List<Livre> getAllLivres();

    Optional<Livre> getLivreById(int code);

    Livre updateLivre(int code, Livre livreDetails);

    void deleteLivre(int code);
    List<Livre> getByEtat(int etatCode);

}
