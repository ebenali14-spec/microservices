package com.studentmanagement.controllers;

import com.studentmanagement.entities.Etudiant;
import com.studentmanagement.services.IEtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api1")
public class EtudiantController {
    @Autowired
    private IEtudiantService etudiantService;

    @GetMapping("/students")
    public List<Etudiant> getAll(){
        return etudiantService.selectAll();
    }

    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable int id){
        return etudiantService.getById(id);
    }

    @GetMapping("/etudiantsByLastName")
    public List<Etudiant> getOneParam(@RequestParam("nom") String nom){
        return etudiantService.getByLastName(nom);
    }

    @GetMapping("/ByVille")
    public List<Etudiant> getEtudiantByVille(@RequestParam("ville") String v){
        return etudiantService.getByVille(v);
    }

    @PostMapping
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant){
        return etudiantService.addEtudiant(etudiant);
    }

    @PutMapping("/{id}")
    public Etudiant updateEtudiant (@RequestBody Etudiant etudiant, @PathVariable int id){
        return etudiantService.updateEtudiant(etudiant,id);
    }

    @DeleteMapping("{id}")
    public boolean deleteEtudiantById(@PathVariable int id){
        return etudiantService.deleteById(id);
    }
}
