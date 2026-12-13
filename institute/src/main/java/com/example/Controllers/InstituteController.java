
package com.example.institute.Controllers;

import com.example.institute.Services.InstituteService;
import com.example.institute.models.ResponseModel;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/institut")
public class InstituteController {

    private final InstituteService service;

    public InstituteController(InstituteService service) {
        this.service = service;
    }

    @GetMapping("/institut-avec-etudiants/{id}")
    public ResponseEntity<ResponseModel> institutAvecEtudiants(
            @PathVariable("id") Integer id) {

        return ResponseEntity.ok(
                service.etudiantsAvecInstituts(id)
        );
    }
}
