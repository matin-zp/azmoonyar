package org.firstspringtest.dto.student;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentRequestDTO {

    @NotBlank(message = "First name cannot be empty")
    @Size(max = 50)
    private String firstName;

    @NotBlank(message = "Last name cannot be empty")
    @Size(max = 50)
    private String lastName;

    @NotBlank(message = "Student number cannot be empty")
    @Size(max = 20)
    private String studentNumber;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }
}
