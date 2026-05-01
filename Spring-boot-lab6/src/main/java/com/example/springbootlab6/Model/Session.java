package com.example.springbootlab6.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Session {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Course ID cannot be empty")
    private String courseId;

    @NotEmpty(message = "Room number cannot be empty")
    private String roomNumber;

    @NotEmpty(message = "Day cannot be empty")
    @Pattern(regexp = "^(Sunday|Monday|Tuesday|Wednesday|Thursday|Friday|Saturday)$", message = "Invalid day name")
    private String day;

    @NotNull(message = "Time cannot be empty")
    private LocalDateTime time;


}