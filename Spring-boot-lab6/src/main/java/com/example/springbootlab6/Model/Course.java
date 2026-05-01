package com.example.springbootlab6.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Course name cannot be empty")
    @Size(min = 3, message = "Name must be more than 3 characters")
    private String name;

    @NotEmpty(message = "Teacher ID cannot be empty")
    private String teacherId;

    @NotNull(message = "Credit hours cannot be null")
    @Positive(message = "Hours must be a positive number")
    @Min(value = 1, message = "Credit hours must be at least 1")
    private int creditHours;

    @NotEmpty(message = "Department cannot be empty")
    private String department;
}
