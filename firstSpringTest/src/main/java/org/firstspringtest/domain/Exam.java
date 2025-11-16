package org.firstspringtest.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "exams")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    @OneToOne
    @JoinColumn(name = "course_id", unique = true)
    private Course course;

    @ManyToOne
    private Room room;

    public Exam() {}

    public Exam(Course course, LocalDateTime startDate, LocalDateTime endDate, String name) {
        this.course = course;
        this.startDate = startDate;
        this.endDate = endDate;
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDateTime getStartDate() { return startDate; }
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }

    public LocalDateTime getEndDate() { return endDate; }
    public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) {
        this.course = course;
        if (course.getExam() != this) {
            course.setExam(this);
        }
    }

    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Exam)) return false;
        Exam exam = (Exam) o;
        return id != null && id.equals(exam.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Exam{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }
}
