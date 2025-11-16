package org.firstspringtest.service;

import org.firstspringtest.domain.Teacher;
import org.firstspringtest.domain.Course;
import org.firstspringtest.repository.TeacherRepository;
import org.firstspringtest.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    public TeacherService(TeacherRepository teacherRepository, CourseRepository courseRepository) {
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
    }

    // -----------------------------
    // استادها
    // -----------------------------

    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    public Teacher updateTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }

    // -----------------------------
    // مدیریت کلاس‌ها
    // -----------------------------

    public boolean addCourseToTeacher(Long teacherId, Long courseId) {
        Optional<Teacher> teacherOpt = teacherRepository.findById(teacherId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);

        if (teacherOpt.isPresent() && courseOpt.isPresent()) {
            Teacher teacher = teacherOpt.get();
            Course course = courseOpt.get();

            course.setTeacher(teacher); // اضافه کردن دوطرفه
            teacher.addCourse(course);   // مطمئن شدن از وجود کلاس در لیست استاد

            teacherRepository.save(teacher);
            return true;
        }
        return false;
    }

    public List<Course> getCoursesOfTeacher(Long teacherId) {
        return teacherRepository.findById(teacherId)
                .map(Teacher::getCourses)
                .orElse(List.of());
    }
}
