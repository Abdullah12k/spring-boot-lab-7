package com.example.springbootlab6.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Assignment {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Course ID cannot be empty")
    private String courseId;

    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 5, message = "Title must be at least 5 characters")
    private String title;

    @NotNull(message = "Marks cannot be null")
    @PositiveOrZero(message = "Marks cannot be negative")
    private double marks;

    @NotNull(message = "Due date cannot be empty")
    private LocalDateTime dueDate;
}