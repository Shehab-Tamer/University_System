package com.example.University_System.Repository_Layer;

import com.example.University_System.Entity_Layer.Faculties;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Faculty_Repository extends JpaRepository<Faculties, Long> {
    Optional<Faculties> findByEmail(String email);
    boolean existsByEmail(String email);
}