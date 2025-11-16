package org.firstspringtest.mapper;

import org.firstspringtest.domain.Teacher;
import org.firstspringtest.dto.teacher.TeacherRequestDTO;
import org.firstspringtest.dto.teacher.TeacherResponseDTO;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {
    private final ModelMapper modelMapper;

    public TeacherMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Teacher toEntity(TeacherRequestDTO dto) {
        return modelMapper.map(dto, Teacher.class);
    }

    public TeacherResponseDTO toResponseDTO(Teacher teacher) {
        return modelMapper.map(teacher, TeacherResponseDTO.class);
    }
}
