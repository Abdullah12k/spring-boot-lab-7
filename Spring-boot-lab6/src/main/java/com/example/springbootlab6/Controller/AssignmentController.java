package com.example.springbootlab6.Controller;

import com.example.springbootlab6.Api.ApiResponse;
import com.example.springbootlab6.Model.Assignment;
import com.example.springbootlab6.Service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/assignment")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAssignments() {
        return ResponseEntity.status(200).body(assignmentService.getAssignments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAssignment(@RequestBody @Valid Assignment assignment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        assignmentService.addAssignment(assignment);
        return ResponseEntity.status(200).body(new ApiResponse("Assignment added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable String id, @RequestBody @Valid Assignment assignment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = assignmentService.updateAssignment(id, assignment);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment ID not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable String id) {
        boolean isDeleted = assignmentService.deleteAssignment(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment ID not found"));
    }


    @GetMapping("/overdue")
    public ResponseEntity<?> getOverdue() {
        ArrayList<Assignment> overdue = assignmentService.getOverdue();
        return ResponseEntity.status(200).body(overdue);
    }

    @GetMapping("/average/{courseId}")
    public ResponseEntity<?> getAverage(@PathVariable String courseId) {
        double average = assignmentService.getAvgMarks(courseId);
        if (average == 0) {
            return ResponseEntity.status(400).body(new ApiResponse("No assignments found for this course or average is 0"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Average marks for course " + courseId + " is: " + average));
    }

    @GetMapping("/between/{start}/{end}")
    public ResponseEntity<?> getBetween(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        ArrayList<Assignment> assignments = assignmentService.getBetween(start, end);

        if (assignments.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No assignments found between these dates"));
        }

        return ResponseEntity.status(200).body(assignments);
    }

    @GetMapping("/close")
    public ResponseEntity<?> getClose() {
        return ResponseEntity.status(200).body(assignmentService.getClose());
    }
}