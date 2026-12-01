package com.example.empruntmangement.services;

import com.example.empruntmangement.entities.EmpruntDTO;
import com.example.empruntmangement.entities.EmpruntMessage;
import com.example.empruntmangement.entities.Etudiant;
import com.example.empruntmangement.entities.LIvre;
import com.example.empruntmangement.repositories.EtudiantRepo;
import com.example.empruntmangement.repositories.LivreRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpruntService implements  IEmpruntService {
    @Autowired
    LivreRepo livreRepository;
    @Autowired
    EtudiantRepo etudiantRepository;


    @Autowired
    private KafkaTemplate<String, EmpruntMessage> kafkaTemplate;
    public void sendEmpruntRequest(EmpruntDTO emprunt){
        EmpruntMessage event = new EmpruntMessage();
        event.setEmpruntId(emprunt.getEtudiantCode());
        event.setResourceId(emprunt.getLivreCode());
        event.setStatut(emprunt.getStatut());

        kafkaTemplate.send("student-topic", event);
    }


    public EmpruntDTO emprunterLivre(EmpruntDTO dto) {
        Etudiant etudiant = etudiantRepository.findById(dto.getEtudiantCode())
                .orElseGet(() -> {
                    Etudiant e = new Etudiant();
                    e.setCode(dto.getEtudiantCode());
                    e.setNom(dto.getEtudiantNom());
                    e.setPrenom(dto.getEtudiantPrenom());
                    return etudiantRepository.save(e);
                });

        LIvre livre = livreRepository.findById(dto.getLivreCode())
                .orElseGet(() -> {
                    LIvre l = new LIvre();
                    l.setCode(dto.getLivreCode());
                    l.setTitre(dto.getLivreTitre());
                    l.setIsbn(dto.getLivreIsbn());
                    l.setEtat("DISPONIBLE");
                    return livreRepository.save(l);
                });

        if ("EMPRUNTE".equalsIgnoreCase(livre.getEtat())) {
            throw new RuntimeException("Le livre '" + livre.getTitre() + "' est déjà emprunté.");
        }

        livre.setEtat("EMPRUNTE");
        livreRepository.save(livre);

        etudiant.getLivres().add(livre);
        etudiantRepository.save(etudiant);
        sendEmpruntRequest(dto);
        return toDTO(etudiant, livre);
    }

    public EmpruntDTO retournerLivre(EmpruntDTO dto) {
        Etudiant etudiant = etudiantRepository.findById(dto.getEtudiantCode())
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé : " + dto.getEtudiantCode()));

        LIvre livre = livreRepository.findById(dto.getLivreCode())
                .orElseThrow(() -> new RuntimeException("Livre non trouvé : " + dto.getLivreCode()));

        boolean removed = etudiant.getLivres().removeIf(l -> l.getCode() == dto.getLivreCode());
        if (!removed) {
            throw new RuntimeException("Cet étudiant n'a pas emprunté ce livre.");
        }

        livre.setEtat("DISPONIBLE");
        livreRepository.save(livre);
        etudiantRepository.save(etudiant);
sendEmpruntRequest(dto);
        return toDTO(etudiant, livre);
    }

    public List<LIvre> getLivresParEtudiant(int etudiantCode) {
        Etudiant etudiant = etudiantRepository.findById(etudiantCode)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé : " + etudiantCode));

        return etudiant.getLivres();
    }


    private EmpruntDTO toDTO(Etudiant etudiant, LIvre livre) {
        EmpruntDTO dto = new EmpruntDTO();
        dto.setEtudiantCode(etudiant.getCode());
        dto.setEtudiantNom(etudiant.getNom());
        dto.setEtudiantPrenom(etudiant.getPrenom());
        dto.setLivreCode(livre.getCode());
        dto.setLivreTitre(livre.getTitre());
        dto.setLivreIsbn(livre.getIsbn());
        dto.setLivreEtat(livre.getEtat());
        return dto;
    }
}