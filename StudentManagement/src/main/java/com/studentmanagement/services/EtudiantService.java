package com.studentmanagement.services;

import com.example.empruntmangement.entities.EmpruntMessage;
import com.studentmanagement.entities.Etudiant;
import com.studentmanagement.repositories.EtudiantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService implements IEtudiantService{
    @Autowired
    private EtudiantRepo etudiantRepo;


    @Override
    public Etudiant addEtudiant(Etudiant etudiant) {
        return etudiantRepo.save(etudiant);
    }

    @Override
    public List<Etudiant> selectAll() {
        return etudiantRepo.findAll();
    }

    @Override
    public Etudiant getById(int id) {
        return etudiantRepo.findById(id).get();
    }

    @Override
    public Etudiant updateEtudiant(Etudiant etudiant, int id) {
        Etudiant e=etudiantRepo.findById(id).get();
        e.setNom(etudiant.getNom());
        e.setPrenom(etudiant.getPrenom());
        e.setDateNaissance(etudiant.getDateNaissance());
        e.setAdresse(etudiant.getAdresse());

        return etudiantRepo.save(e);
    }

    @Override
    public List<Etudiant> getByLastName(String nom) {
        return etudiantRepo.findByNom(nom);
    }

    @Override
    public boolean deleteById(int id) {
        return etudiantRepo.deleteEtudiantById(id);
    }

    @Override
    public List<Etudiant> getByVille(String ville) {
        return etudiantRepo.findByVille(ville);
    }

    @KafkaListener(topics = "student-topic", groupId = "student")
    public void consume(EmpruntMessage event) {

        System.out.println("Message reçu: " + event.toString());

        // logique métier
        // vérifier si étudiant a < 3 emprunts
    }
}
