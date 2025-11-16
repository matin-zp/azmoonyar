package org.firstspringtest.controller;

import org.firstspringtest.domain.Course;
import org.firstspringtest.domain.Student;
import org.firstspringtest.domain.Teacher;
import org.firstspringtest.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return courseService.addCourse(course);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    // -----------------------------
    // اختصاص استاد به کلاس
    // -----------------------------
    @PostMapping("/{courseId}/teacher/{teacherId}")
    public ResponseEntity<Void> assignTeacher(@PathVariable Long courseId, @PathVariable Long teacherId) {
        boolean success = courseService.assignTeacherToCourse(courseId, teacherId);
        return success ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // -----------------------------
    // مدیریت دانشجوها
    // -----------------------------
    @PostMapping("/{courseId}/students/{studentId}")
    public ResponseEntity<Void> addStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        boolean success = courseService.addStudentToCourse(courseId, studentId);
        return success ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/{courseId}/students")
    public ResponseEntity<List<Student>> getStudents(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.getStudentsOfCourse(courseId));
    }
}
