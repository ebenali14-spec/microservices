package com.example.empruntmangement.controllers;

import com.example.empruntmangement.entities.EmpruntDTO;
import com.example.empruntmangement.entities.Etudiant;
import com.example.empruntmangement.entities.LIvre;
import com.example.empruntmangement.services.IEmpruntService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api3")
public class EmpruntController {

    @Autowired
    IEmpruntService empruntService;

    @PostMapping("/emprunter")
    public ResponseEntity<?> emprunterLivre(@RequestBody EmpruntDTO dto) {
        try {
            return ResponseEntity.ok(empruntService.emprunterLivre(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/retourner")
    public ResponseEntity<?> retournerLivre(@RequestBody EmpruntDTO dto) {
        try {
            return ResponseEntity.ok(empruntService.retournerLivre(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/etudiant/{code}")
    public ResponseEntity<?> getLivresParEtudiant(@PathVariable int code) {
        try {
            return ResponseEntity.ok(empruntService.getLivresParEtudiant(code));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}