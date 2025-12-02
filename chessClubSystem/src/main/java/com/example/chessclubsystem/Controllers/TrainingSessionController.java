package com.example.chessclubsystem.Controllers;

import com.example.chessclubsystem.Api.ApiResponse;
import com.example.chessclubsystem.Models.TrainingSession;
import com.example.chessclubsystem.Services.TrainingSessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/session")
public class TrainingSessionController {

    private final TrainingSessionService sessionService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllSessions() {
        List<TrainingSession> sessions = sessionService.getAllSessions();
        return ResponseEntity.status(200).body(sessions);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addSession(@Valid @RequestBody TrainingSession session) {
        sessionService.addSession(session);
        return ResponseEntity.status(200).body(new ApiResponse("Training session added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSession(@PathVariable Integer id,
                                           @Valid @RequestBody TrainingSession session) {
        sessionService.updateSession(id, session);
        return ResponseEntity.status(200).body(new ApiResponse("session updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSession(@PathVariable Integer id) {

        sessionService.deleteSession(id);
        return ResponseEntity.status(200).body(new ApiResponse("Training session deleted successfully"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getSessionById(@PathVariable Integer id) {

        TrainingSession session = sessionService.getSessionById(id);

        if (session == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Training session not found"));
        }

        return ResponseEntity.status(200).body(session);
    }

    @GetMapping("/coach/{coachId}")
    public ResponseEntity<?> getSessionsByCoach(@PathVariable Integer coachId) {
        List<TrainingSession> sessions = sessionService.getSessionsByCoach(coachId);
        if (sessions.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No sessions found for this coach"));
        }
        return ResponseEntity.status(200).body(sessions);
    }
}

