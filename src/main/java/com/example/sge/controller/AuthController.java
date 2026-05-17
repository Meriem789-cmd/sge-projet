package com.example.sge.controller;

import com.example.sge.model.Utilisateur;
import com.example.sge.repository.UtilisateurRepository;
import com.example.sge.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody Utilisateur utilisateur) {

        utilisateur.setPassword(
                passwordEncoder.encode(utilisateur.getPassword())
        );

        utilisateurRepository.save(utilisateur);

        return "Utilisateur enregistré avec succès";
    }

    @PostMapping("/login")
    public String login(@RequestBody Utilisateur utilisateur) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        utilisateur.getUsername(),
                        utilisateur.getPassword()
                )
        );

        return jwtUtil.generateToken(
                utilisateur.getUsername()
        );
    }
}