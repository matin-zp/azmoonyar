package org.firstspringtest.dto.course;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CourseRequestDTO {

    @NotBlank(message = "Course name cannot be empty")
    @Size(max = 100, message = "Course name too long")
    private String courseName;

    @NotBlank(message = "Course code cannot be empty")
    @Size(max = 20, message = "Course code too long")
    private String courseCode;

    @NotNull(message = "Teacher ID is required")
    private Long teacherId;  // فقط آیدی استاد رو از سمت کاربر می‌گیریم

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }
}
