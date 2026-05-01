package com.example.springbootlab6.Controller;


import com.example.springbootlab6.Api.ApiResponse;
import com.example.springbootlab6.Model.Course;
import com.example.springbootlab6.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getCourses() {
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable String id, @RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = courseService.updateCourse(id, course);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course ID not found"));
    }

    @GetMapping("/total-hours/{dept}")
    public ResponseEntity<?> getTotalHours(@PathVariable String dept) {
        int hours = courseService.getTotalHours(dept);
        if (hours == 0) {
            return ResponseEntity.status(400).body(new ApiResponse("No courses found for this department"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Total credit hours: " + hours));
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<?> getByTeacher(@PathVariable String teacherId) {
        ArrayList<Course> result = courseService.getCoursesByTeacher(teacherId);
        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No courses found for this teacher"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/change-teacher/{courseId}/{newTeacherId}")
    public ResponseEntity<?> updateTeacher(@PathVariable String courseId, @PathVariable String newTeacherId) {
        boolean isUpdated = courseService.updateTeacher(courseId, newTeacherId);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Teacher updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course ID not found"));
    }

    @PutMapping("/change-dept/{id}/{newDept}")
    public ResponseEntity<?> changeDepartment(@PathVariable String id, @PathVariable String newDept) {
        boolean isChanged = courseService.changeDepartment(id, newDept);
        if (isChanged) {
            return ResponseEntity.status(200).body(new ApiResponse("Department changed successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course ID not found"));
    }
}