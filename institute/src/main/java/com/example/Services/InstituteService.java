package com.example.institute.Services;

import com.example.institute.Entities.Institute;
import com.example.institute.Repositories.InstRepository;
import com.example.institute.Interfaces.StudentClient;
import com.example.institute.models.Student;
import com.example.institute.models.ResponseModel;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstituteService {

    private final InstRepository repository;
    private final StudentClient client;

    public InstituteService(
            InstRepository repository,
            StudentClient client) {

        this.repository = repository;
        this.client = client;
    }

    public ResponseModel etudiantsAvecInstituts(Integer id) {

        Institute institute = repository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        List<Student> etudiants =
                client.etudiantsAvecInstituts(id);

        return ResponseModel.builder()
                .name(institute.getName())
                .email(institute.getEmail())
                .etudiants(etudiants)
                .build();
    }
}