package com.example.sge.service;

import com.example.sge.model.Etudiant;
import com.example.sge.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    // Ajouter étudiant
    public Etudiant ajouterEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    // Afficher tous les étudiants
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    // Afficher étudiant par id
    public Optional<Etudiant> getEtudiantById(Long id) {
        return etudiantRepository.findById(id);
    }

    // Modifier étudiant
    public Etudiant modifierEtudiant(Long id, Etudiant nouvelEtudiant) {

        return etudiantRepository.findById(id)
                .map(etudiant -> {

                    etudiant.setNom(nouvelEtudiant.getNom());
                    etudiant.setPrenom(nouvelEtudiant.getPrenom());
                    etudiant.setEmail(nouvelEtudiant.getEmail());
                    etudiant.setDateNaissance(nouvelEtudiant.getDateNaissance());
                    etudiant.setModule(nouvelEtudiant.getModule());

                    return etudiantRepository.save(etudiant);

                }).orElseThrow(() -> new RuntimeException("Etudiant non trouvé"));
    }

    // Supprimer étudiant
    public void supprimerEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }
}