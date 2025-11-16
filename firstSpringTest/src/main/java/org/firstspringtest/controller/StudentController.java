package org.firstspringtest.controller;

import org.firstspringtest.domain.Student;
import org.firstspringtest.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.getStudentById(id)
                .map(existing -> {
                    student.setId(id);
                    return ResponseEntity.ok(studentService.updateStudent(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // -----------------------------
    // مدیریت کلاس‌ها برای دانشجو
    // -----------------------------
    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<Void> addCourseToStudent(@PathVariable Long studentId, @PathVariable Long courseId) {
        boolean success = studentService.addCourseToStudent(studentId, courseId);
        return success ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
