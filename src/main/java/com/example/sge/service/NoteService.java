package com.example.sge.service;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.model.Etudiant;
import com.example.sge.model.Note;
import com.example.sge.repository.EtudiantRepository;
import com.example.sge.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    // Ajouter note
    public Note ajouterNote(Note note) {

        if (note.getValeur() < 0 || note.getValeur() > 20) {
            throw new RuntimeException("La note doit être entre 0 et 20");
        }

        Note saved = noteRepository.save(note);

        mettreAJourMoyenne(note.getEtudiant().getId());

        return saved;
    }

    // Liste notes étudiant
    public List<Note> listerParEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }

    // Liste notes module
    public List<Note> listerParModule(Long moduleId) {
        return noteRepository.findByModuleId(moduleId);
    }

    // Calcul moyenne
    public double calculerMoyenne(Long etudiantId) {

        Double moyenne = noteRepository.calculerMoyenne(etudiantId);

        return moyenne != null ? moyenne : 0;
    }

    // Mise à jour moyenne étudiant
    public void mettreAJourMoyenne(Long etudiantId) {

        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RuntimeException("Etudiant introuvable"));

        double moyenne = calculerMoyenne(etudiantId);

        etudiant.setMoyenne(moyenne);

        etudiantRepository.save(etudiant);
    }

    // Modifier note
    public Note modifier(Long id, Note nouvelleNote) {

        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note introuvable"));

        note.setValeur(nouvelleNote.getValeur());

        Note updated = noteRepository.save(note);

        mettreAJourMoyenne(note.getEtudiant().getId());

        return updated;
    }

    // Supprimer note
    public void supprimer(Long id) {

        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note introuvable"));

        Long etudiantId = note.getEtudiant().getId();

        noteRepository.delete(note);

        mettreAJourMoyenne(etudiantId);
    }

    // Mention
    public String calculerMention(double moyenne) {

        if (moyenne >= 16)
            return "Excellent";

        else if (moyenne >= 14)
            return "Très bien";

        else if (moyenne >= 12)
            return "Bien";

        else if (moyenne >= 10)
            return "Passable";

        else
            return "Ajourné";
    }

    // Bulletin d'un étudiant
    public BulletinDTO genererBulletin(Long etudiantId) {

        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RuntimeException("Etudiant introuvable"));

        List<Note> notes = noteRepository.findByEtudiantId(etudiantId);

        double moyenne = calculerMoyenne(etudiantId);

        String mention = calculerMention(moyenne);

        boolean admis = moyenne >= 10;

        return new BulletinDTO(
                etudiant,
                notes,
                moyenne,
                mention,
                admis
        );
    }

    // Tous les bulletins
    public List<BulletinDTO> tousLesBulletins() {

        List<Etudiant> etudiants = etudiantRepository.findAll();

        return etudiants.stream()
                .map(etudiant -> genererBulletin(etudiant.getId()))
                .toList();
    }
}