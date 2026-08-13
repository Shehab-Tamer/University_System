package com.example.University_System.Service_Layer;

import com.example.University_System.DTO_Layer.Student_DTO;
import com.example.University_System.Entity_Layer.Students;
import com.example.University_System.Exception_Layer.DuplicateEmail;
import com.example.University_System.Exception_Layer.ResourceNotFound;
import com.example.University_System.Mapper_Layer.Student_Mapper;
import com.example.University_System.Repository_Layer.Student_Repository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class Student_ServiceImpl implements Student_Service {

    private final Student_Repository studentRepository;
    private final Student_Mapper studentMapper;

    @Override
    public Student_DTO create(Student_DTO studentDTO) {
        if (studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new DuplicateEmail("A student with this email already exists: " + studentDTO.getEmail());
        }
        Students student = studentMapper.toEntity(studentDTO);
        return studentMapper.toDto(studentRepository.save(student));
    }

    @Override
    @Transactional(readOnly = true)
    public Student_DTO getById(Long id) {
        Students student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Student not found with id: " + id));
        return studentMapper.toDto(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student_DTO> getAll() {
        return studentMapper.toDtoList(studentRepository.findAll());
    }

    @Override
    public Student_DTO update(Long id, Student_DTO studentDTO) {
        Students existing = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Student not found with id: " + id));

        // If the email is changing, make sure the new one isn't already taken by someone else
        if (!existing.getEmail().equalsIgnoreCase(studentDTO.getEmail())
                && studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new DuplicateEmail ("A student with this email already exists: " + studentDTO.getEmail());
        }

        existing.setFirstName(studentDTO.getFirstName());
        existing.setLastName(studentDTO.getLastName());
        existing.setEmail(studentDTO.getEmail());
        existing.setLevel(studentDTO.getLevel());
        existing.setEnrollmentDate(studentDTO.getEnrollmentDate());

        return studentMapper.toDto(studentRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFound("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}