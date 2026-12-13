
package com.example.student.controller;

import com.example.student.entities.Etudiant;
import com.example.student.services.EtudiantService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/etudiant")
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    @GetMapping("/instituts/{id}")
    public List<Etudiant> findAllByInstitutId(
            @PathVariable Integer id) {

        return service.findAllByInstitutId(id);
    }
}
