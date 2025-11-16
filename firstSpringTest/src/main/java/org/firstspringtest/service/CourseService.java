package org.firstspringtest.service;

import org.firstspringtest.domain.Course;
import org.firstspringtest.domain.Student;
import org.firstspringtest.domain.Teacher;
import org.firstspringtest.domain.Exam;
import org.firstspringtest.repository.CourseRepository;
import org.firstspringtest.repository.StudentRepository;
import org.firstspringtest.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public CourseService(CourseRepository courseRepository,
                         StudentRepository studentRepository,
                         TeacherRepository teacherRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    // -----------------------------
    // مدیریت کلاس‌ها
    // -----------------------------

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);

    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    // -----------------------------
    // اختصاص استاد به کلاس
    // -----------------------------
    public boolean assignTeacherToCourse(Long courseId, Long teacherId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        Optional<Teacher> teacherOpt = teacherRepository.findById(teacherId);

        if (courseOpt.isPresent() && teacherOpt.isPresent()) {
            Course course = courseOpt.get();
            Teacher teacher = teacherOpt.get();

            course.setTeacher(teacher);
            teacher.addCourse(course);

            courseRepository.save(course);
            return true;
        }
        return false;
    }

    // -----------------------------
    // مدیریت دانشجوها
    // -----------------------------
    public boolean addStudentToCourse(Long courseId, Long studentId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        Optional<Student> studentOpt = studentRepository.findById(studentId);

        if (courseOpt.isPresent() && studentOpt.isPresent()) {
            Course course = courseOpt.get();
            Student student = studentOpt.get();

            course.addStudent(student);
            student.addCourse(course);

            courseRepository.save(course);
            return true;
        }
        return false;
    }

    public List<Student> getStudentsOfCourse(Long courseId) {
        return courseRepository.findById(courseId)
                .map(Course::getStudents)
                .orElse(List.of());
    }

    // -----------------------------
    // مدیریت امتحان
    // -----------------------------
    public boolean assignExamToCourse(Long courseId, Exam exam) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);

        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            exam.setCourse(course);
            course.setExam(exam);

            courseRepository.save(course);
            return true;
        }
        return false;
    }
}
