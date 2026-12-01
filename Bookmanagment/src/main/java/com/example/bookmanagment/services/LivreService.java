package com.example.bookmanagment.services;

import com.example.bookmanagment.entities.EtatLivre;
import com.example.bookmanagment.entities.Livre;
import com.example.bookmanagment.repositories.EtatLivreRepository;
import com.example.bookmanagment.repositories.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivreService implements  IlivreService{
    @Autowired
    private LivreRepository livreRepository;
    @Autowired
    private EtatLivreRepository etatLivreRepository;
    public Livre saveLivre(Livre livre) {

        if (livre.getEtatLivre() != null && livre.getEtatLivre().getCode() != 0) {
            EtatLivre etat = etatLivreRepository.findById(livre.getEtatLivre().getCode())
                    .orElseThrow(() -> new RuntimeException("EtatLivre non trouvé"));
            livre.setEtatLivre(etat);
        }
        return livreRepository.save(livre);
    }

    public Livre updateLivre(int code, Livre livreDetails) {
        Livre livre = livreRepository.findById(code)
                .orElseThrow(() -> new RuntimeException("Livre non trouvé : " + code));

        livre.setIsbn(livreDetails.getIsbn());
        livre.setTitre(livreDetails.getTitre());
        livre.setAuteur(livreDetails.getAuteur());
        livre.setDatePublication(livreDetails.getDatePublication());
        livre.setNbCopies(livreDetails.getNbCopies());

        if (livreDetails.getEtatLivre() != null && livreDetails.getEtatLivre().getCode() != 0) {
            EtatLivre etat = etatLivreRepository.findById(livreDetails.getEtatLivre().getCode())
                    .orElseThrow(() -> new RuntimeException("EtatLivre non trouvé"));
            livre.setEtatLivre(etat);
        }

        return livreRepository.save(livre);
    }


    public List<Livre> getAllLivres() {
        return livreRepository.findAll();
    }

    public Optional<Livre> getLivreById(int code) {
        return livreRepository.findById(code);
    }


    public void deleteLivre(int code) {
        if (!livreRepository.existsById(code)) {
            throw new RuntimeException("Livre non trouvé avec le code : " + code);
        }
        livreRepository.deleteById(code);
    }

    public List<Livre> getByEtat(int etatCode) {
        return livreRepository.findByEtatLivre_Code(etatCode);
    }

   }
