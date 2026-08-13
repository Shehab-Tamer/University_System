package com.example.University_System.Mapper_Layer;

import com.example.University_System.DTO_Layer.Student_DTO;
import com.example.University_System.Entity_Layer.Students;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface Student_Mapper {

    Student_DTO toDto(Students student);

    Students toEntity(Student_DTO studentDTO);

    List<Student_DTO> toDtoList(List<Students> students);
}