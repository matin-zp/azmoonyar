package org.firstspringtest.service;

import org.firstspringtest.domain.Exam;
import org.firstspringtest.domain.Course;
import org.firstspringtest.domain.Room;
import org.firstspringtest.repository.ExamRepository;
import org.firstspringtest.repository.CourseRepository;
import org.firstspringtest.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ExamService {

    private final ExamRepository examRepository;
    private final CourseRepository courseRepository;
    private final RoomRepository roomRepository;

    public ExamService(ExamRepository examRepository,
                       CourseRepository courseRepository,
                       RoomRepository roomRepository) {
        this.examRepository = examRepository;
        this.courseRepository = courseRepository;
        this.roomRepository = roomRepository;
    }

    // -----------------------------
    // CRUD امتحان
    // -----------------------------
    public Exam addExam(Exam exam) {
        return examRepository.save(exam);
    }

    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    public Optional<Exam> getExamById(Long id) {
        return examRepository.findById(id);
    }

    public void deleteExam(Long id) {
        examRepository.deleteById(id);
    }

    // -----------------------------
    // مدیریت ارتباط با کلاس
    // -----------------------------
    public boolean assignExamToCourse(Long examId, Long courseId) {
        Optional<Exam> examOpt = examRepository.findById(examId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);

        if (examOpt.isPresent() && courseOpt.isPresent()) {
            Exam exam = examOpt.get();
            Course course = courseOpt.get();

            exam.setCourse(course);
            course.setExam(exam);

            examRepository.save(exam);
            return true;
        }
        return false;
    }

    // -----------------------------
    // تخصیص سالن امتحان
    // -----------------------------
    public boolean assignRoomToExam(Long examId, Long roomId) {
        Optional<Exam> examOpt = examRepository.findById(examId);
        Optional<Room> roomOpt = roomRepository.findById(roomId);

        if (examOpt.isPresent() && roomOpt.isPresent()) {
            Exam exam = examOpt.get();
            Room room = roomOpt.get();

            // می‌تونیم یه فیلد room تو Exam اضافه کنیم
            // exam.setRoom(room);

            examRepository.save(exam);
            return true;
        }
        return false;
    }

    // -----------------------------
    // بررسی تداخل زمانی امتحانات
    // -----------------------------
    public boolean isExamTimeAvailable(LocalDateTime start, LocalDateTime end, Room room) {
        List<Exam> exams = examRepository.findAll(); // می‌تونیم بعداً با query بهینه کنیم

        for (Exam e : exams) {
            // اگر اتاق یکسان و زمان تداخل داشته باشه
            if (room.equals(/*e.getRoom()*/room)) {
                if (start.isBefore(e.getEndDate()) && end.isAfter(e.getStartDate())) {
                    return false;
                }
            }
        }
        return true;
    }
}
