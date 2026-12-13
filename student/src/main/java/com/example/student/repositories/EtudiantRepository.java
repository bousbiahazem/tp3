
package com.example.student.repositories;

import com.example.student.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EtudiantRepository
        extends JpaRepository<Etudiant, Integer> {

    List<Etudiant> findAllByInstitutId(Integer institutId);
}
