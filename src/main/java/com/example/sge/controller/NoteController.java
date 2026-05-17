package com.example.sge.controller;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.model.Note;
import com.example.sge.service.NoteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    // Ajouter note
    @PostMapping
    public Note ajouter(@RequestBody Note note) {
        return noteService.ajouterNote(note);
    }

    // Notes d'un étudiant
    @GetMapping("/etudiant/{id}")
    public List<Note> listerParEtudiant(@PathVariable Long id) {
        return noteService.listerParEtudiant(id);
    }

    // Notes d'un module
    @GetMapping("/module/{id}")
    public List<Note> listerParModule(@PathVariable Long id) {
        return noteService.listerParModule(id);
    }

    // Moyenne étudiant
    @GetMapping("/moyenne/{id}")
    public double moyenne(@PathVariable Long id) {
        return noteService.calculerMoyenne(id);
    }

    // Modifier note
    @PutMapping("/{id}")
    public Note modifier(
            @PathVariable Long id,
            @RequestBody Note note
    ) {

        return noteService.modifier(id, note);
    }

    // Supprimer note
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        noteService.supprimer(id);
    }
}