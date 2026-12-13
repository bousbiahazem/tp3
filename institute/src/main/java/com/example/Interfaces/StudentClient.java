package com.example.institute.Interfaces;

import com.example.institute.models.Student;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "etudiant-api",
        url = "http://localhost:8091/api/etudiant"
)
public interface StudentClient {

    @GetMapping("/instituts/{id}")
    List<Student> etudiantsAvecInstituts(
            @PathVariable("id") Integer id
    );
}