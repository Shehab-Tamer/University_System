package com.example.University_System.Controller_Layer;

import com.example.University_System.DTO_Layer.Student_DTO;
import com.example.University_System.Service_Layer.Student_Service;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class Student_Controller {

    private final Student_Service studentService;

    @PostMapping
    public ResponseEntity<Student_DTO> create(@Valid @RequestBody Student_DTO studentDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(studentDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student_DTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<Student_DTO>> getAll() {
        return ResponseEntity.ok(studentService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student_DTO> update(@PathVariable Long id, @Valid @RequestBody Student_DTO studentDTO) {
        return ResponseEntity.ok(studentService.update(id, studentDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
