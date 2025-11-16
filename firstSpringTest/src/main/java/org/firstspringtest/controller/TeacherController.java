package org.firstspringtest.controller;

import org.firstspringtest.domain.Teacher;
import org.firstspringtest.domain.Course;
import org.firstspringtest.service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    // -----------------------------
    // CRUD استاد
    // -----------------------------
    @GetMapping
    public List<Teacher> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Teacher> getTeacherById(@PathVariable Long id) {
        return teacherService.getTeacherById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return teacherService.addTeacher(teacher);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Teacher> updateTeacher(@PathVariable Long id, @RequestBody Teacher teacher) {
        return teacherService.getTeacherById(id)
                .map(existing -> {
                    teacher.setId(id);
                    return ResponseEntity.ok(teacherService.updateTeacher(teacher));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.noContent().build();
    }

    // -----------------------------
    // مدیریت کلاس‌ها برای استاد
    // -----------------------------
    @PostMapping("/{teacherId}/courses/{courseId}")
    public ResponseEntity<Void> addCourseToTeacher(@PathVariable Long teacherId, @PathVariable Long courseId) {
        boolean success = teacherService.addCourseToTeacher(teacherId, courseId);
        return success ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/{teacherId}/courses")
    public ResponseEntity<List<Course>> getCoursesOfTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(teacherService.getCoursesOfTeacher(teacherId));
    }
}
