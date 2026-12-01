package com.example.empruntmangement.services;

import com.example.empruntmangement.entities.EmpruntDTO;
import com.example.empruntmangement.entities.Etudiant;
import com.example.empruntmangement.entities.LIvre;

import java.util.List;

public interface IEmpruntService {
    EmpruntDTO emprunterLivre(EmpruntDTO dto);

    EmpruntDTO retournerLivre(EmpruntDTO dto);

    List<LIvre> getLivresParEtudiant(int etudiantCode);
}
