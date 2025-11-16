package org.firstspringtest.mapper;

import org.firstspringtest.domain.Student;
import org.firstspringtest.dto.student.StudentRequestDTO;
import org.firstspringtest.dto.student.StudentResponseDTO;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    private final ModelMapper modelMapper;

    public StudentMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Student toEntity(StudentRequestDTO dto) {
        return modelMapper.map(dto, Student.class);
    }

    public StudentResponseDTO toResponseDTO(Student student) {
        return modelMapper.map(student, StudentResponseDTO.class);
    }
}
