package com.example.University_System.Repository_Layer;

import com.example.University_System.Entity_Layer.Grades;;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface Grade_Repository extends JpaRepository<Grades, Long> {
    List<Grades> findByStudentId(Long studentId);
    List<Grades> findByCourseId(Long courseId);
    Optional<Grades> findByStudentIdAndCourseIdAndSemester(Long studentId, Long courseId, String semester);
}
