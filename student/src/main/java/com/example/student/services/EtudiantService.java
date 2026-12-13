
package com.example.student.services;

import com.example.student.entities.Etudiant;
import com.example.student.repositories.EtudiantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository repository;

    public EtudiantService(EtudiantRepository repository) {
        this.repository = repository;
    }

    public List<Etudiant> findAllByInstitutId(Integer institutId) {
        return repository.findAllByInstitutId(institutId);
    }
}
