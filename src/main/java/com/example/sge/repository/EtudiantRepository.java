package com.example.sge.repository;

import com.example.sge.model.Etudiant;
import com.example.sge.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    List<Etudiant> findByModule(Module module);
}