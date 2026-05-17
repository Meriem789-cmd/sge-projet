package com.example.sge.controller;

import com.example.sge.model.Etudiant;
import com.example.sge.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    // Ajouter étudiant
    @PostMapping
    public Etudiant ajouterEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.ajouterEtudiant(etudiant);
    }

    // Afficher tous les étudiants
    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getAllEtudiants();
    }

    // Afficher étudiant par id
    @GetMapping("/{id}")
    public Optional<Etudiant> getEtudiantById(@PathVariable Long id) {
        return etudiantService.getEtudiantById(id);
    }

    // Modifier étudiant
    @PutMapping("/{id}")
    public Etudiant modifierEtudiant(
            @PathVariable Long id,
            @RequestBody Etudiant etudiant) {

        return etudiantService.modifierEtudiant(id, etudiant);
    }

    // Supprimer étudiant
    @DeleteMapping("/{id}")
    public void supprimerEtudiant(@PathVariable Long id) {
        etudiantService.supprimerEtudiant(id);
    }
}