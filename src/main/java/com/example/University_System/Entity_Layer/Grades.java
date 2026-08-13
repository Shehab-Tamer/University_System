package com.example.University_System.Entity_Layer;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "grades", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"student_id", "course_id", "semester"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Grades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Students student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Courses course;

    @Column(nullable = false, length = 5)
    private String letterGrade; // e.g. A, B+, C

    @Column
    private Double score; // e.g. 92.5

    @Column(nullable = false, length = 20)
    private String semester; // e.g. "Fall 2026"
}