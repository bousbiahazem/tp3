package com.example.institute.Repositories;

import com.example.institute.Entities.Institute;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstRepository
        extends JpaRepository<Institute, Integer> {
}