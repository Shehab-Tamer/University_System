package com.example.University_System.Service_Layer;

import com.example.University_System.DTO_Layer.Student_DTO;
import java.util.List;

public interface Student_Service {
    Student_DTO create(Student_DTO studentDTO);
    Student_DTO getById(Long id);
    List<Student_DTO> getAll();
    Student_DTO update(Long id, Student_DTO studentDTO);
    void delete(Long id);
}