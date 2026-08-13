package com.example.University_System.Repository_Layer;


import com.example.University_System.Entity_Layer.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface Courses_Repository extends JpaRepository<Courses, Long> {
    Optional<Courses> findByCourseCode(String courseCode);
    List<Courses> findByFacultyId(Long facultyId);
    boolean existsByCourseCode(String courseCode);
}
