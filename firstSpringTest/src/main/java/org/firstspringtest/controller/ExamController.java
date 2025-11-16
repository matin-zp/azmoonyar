package org.firstspringtest.controller;

import org.firstspringtest.domain.Exam;
import org.firstspringtest.domain.Room;
import org.firstspringtest.service.ExamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    // -----------------------------
    // CRUD امتحان
    // -----------------------------
    @GetMapping
    public List<Exam> getAllExams() {
        return examService.getAllExams();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exam> getExamById(@PathVariable Long id) {
        return examService.getExamById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Exam addExam(@RequestBody Exam exam) {
        return examService.addExam(exam);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExam(@PathVariable Long id) {
        examService.deleteExam(id);
        return ResponseEntity.noContent().build();
    }

    // -----------------------------
    // اختصاص کلاس به امتحان
    // -----------------------------
    @PostMapping("/{examId}/course/{courseId}")
    public ResponseEntity<Void> assignExamToCourse(@PathVariable Long examId, @PathVariable Long courseId) {
        boolean success = examService.assignExamToCourse(examId, courseId);
        return success ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // -----------------------------
    // اختصاص سالن به امتحان
    // -----------------------------
    @PostMapping("/{examId}/room/{roomId}")
    public ResponseEntity<Void> assignRoomToExam(@PathVariable Long examId, @PathVariable Long roomId) {
        boolean success = examService.assignRoomToExam(examId, roomId);
        return success ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
