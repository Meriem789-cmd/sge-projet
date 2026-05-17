package com.example.sge.controller;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/bulletins")
public class BulletinController {

    @Autowired
    private NoteService noteService;

    @GetMapping
    public String listeBulletins(Model model) {

        List<BulletinDTO> bulletins = noteService.tousLesBulletins();

        model.addAttribute("bulletins", bulletins);

        return "bulletins/liste";
    }

    @GetMapping("/{etudiantId}")
    public String detailBulletin(
            @PathVariable Long etudiantId,
            Model model
    ) {

        BulletinDTO bulletin = noteService.genererBulletin(etudiantId);

        model.addAttribute("bulletin", bulletin);

        return "bulletins/detail";
    }
}