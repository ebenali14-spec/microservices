package com.example.bookmanagment.controllers;

import com.example.bookmanagment.entities.Livre;
import com.example.bookmanagment.services.IlivreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api2")
public class BookController {
    @Autowired
    IlivreService livreService;


    @PostMapping
    public ResponseEntity<?> createLivre(@RequestBody Livre livre) {
        try
        {return ResponseEntity.ok(livreService.saveLivre(livre));}
        catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping("/books")
    public ResponseEntity<List<Livre>> getAllLivres() {
        return ResponseEntity.ok(livreService.getAllLivres());
    }


    @GetMapping("/{code}")
    public ResponseEntity<Livre> getLivreById(@PathVariable int code) {
        return livreService.getLivreById(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{code}")
    public ResponseEntity<Livre> updateLivre(@PathVariable int code, @RequestBody Livre livreDetails) {
        try {
            return ResponseEntity.ok(livreService.updateLivre(code, livreDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteLivre(@PathVariable int code) {
        try {
            livreService.deleteLivre(code);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


}
