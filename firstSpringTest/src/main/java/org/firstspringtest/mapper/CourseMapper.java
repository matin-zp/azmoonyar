package org.firstspringtest.mapper;

import org.firstspringtest.domain.Course;
import org.firstspringtest.dto.course.CourseRequestDTO;
import org.firstspringtest.dto.course.CourseResponseDTO;
import org.firstspringtest.domain.Teacher;
import org.firstspringtest.domain.Student;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CourseMapper {
    private final ModelMapper modelMapper;

    public CourseMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Course toEntity(CourseRequestDTO dto) {
        Course course = modelMapper.map(dto, Course.class);

        // فقط id استاد رو از DTO بگیر، Teacher object جدید نساز
        if (dto.getTeacherId() != null) {
            Teacher teacher = new Teacher();
            teacher.setId(dto.getTeacherId());
            course.setTeacher(teacher);
        }
        return course;
    }

    public CourseResponseDTO toResponseDTO(Course course) {
        CourseResponseDTO dto = modelMapper.map(course, CourseResponseDTO.class);
        dto.setTeacherName(course.getTeacher() != null ?
                course.getTeacher().getFirstName() + " " + course.getTeacher().getLastName() : null);

        dto.setStudentIds(course.getStudents().stream()
                .map(Student::getId)
                .collect(Collectors.toList()));
        return dto;
    }
}
