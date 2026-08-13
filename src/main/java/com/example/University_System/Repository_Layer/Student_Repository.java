package com.example.University_System.Repository_Layer;

import com.example.University_System.Entity_Layer.Students;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Student_Repository extends JpaRepository<Students, Long> {
    Optional<Students> findByEmail(String email);
    boolean existsByEmail(String email);
}