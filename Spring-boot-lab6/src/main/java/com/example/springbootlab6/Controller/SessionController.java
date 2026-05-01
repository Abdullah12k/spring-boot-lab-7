package com.example.springbootlab6.Controller;

import com.example.springbootlab6.Api.ApiResponse;
import com.example.springbootlab6.Model.Session;
import com.example.springbootlab6.Service.SessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/session")
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @GetMapping("/get")
    public ResponseEntity<?> getSessions() {
        return ResponseEntity.status(200).body(sessionService.getSessions());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addSession(@RequestBody @Valid Session session, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        sessionService.addSession(session);
        return ResponseEntity.status(200).body(new ApiResponse("Session added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSession(@PathVariable String id, @RequestBody @Valid Session session, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = sessionService.updateSession(id, session);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Session updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Session ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSession(@PathVariable String id) {
        boolean isDeleted = sessionService.deleteSession(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Session deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Session ID not found"));
    }

    @GetMapping("/room/{room}")
    public ResponseEntity<?> getByRoom(@PathVariable String room) {
        ArrayList<Session> result = sessionService.getSessionsByRoom(room);
        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No sessions found for this room"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/is-used/{room}/{time}")
    public ResponseEntity<?> checkRoomUsage(@PathVariable String room, @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime time) {
        boolean isUsed = sessionService.isRoomUsed(room, time);
        if (isUsed) {
            return ResponseEntity.status(200).body(new ApiResponse("Room is used"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("room is free"));
    }

    @GetMapping("/day/{day}")
    public ResponseEntity<?> getByDay(@PathVariable String day) {
        ArrayList<Session> result = sessionService.getSessionsByDay(day);
        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No sessions found for " + day));
        }
        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/change-room/{id}/{newRoom}")
    public ResponseEntity<?> changeRoom(@PathVariable String id, @PathVariable String newRoom) {
        boolean isChanged = sessionService.updateRoom(id, newRoom);
        if (isChanged) {
            return ResponseEntity.status(200).body(new ApiResponse("Room changed successfully to " + newRoom));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Session ID not found"));
    }
}