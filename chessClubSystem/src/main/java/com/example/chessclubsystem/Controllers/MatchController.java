package com.example.chessclubsystem.Controllers;


import com.example.chessclubsystem.Api.ApiResponse;
import com.example.chessclubsystem.Models.Match;
import com.example.chessclubsystem.Services.ChatGPTService;
import com.example.chessclubsystem.Services.EmailService;
import com.example.chessclubsystem.Services.MatchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/match")
public class MatchController {

    private final MatchService matchService;
    private final EmailService emailService;
    private final ChatGPTService chatGPTService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMatches() {
        List<Match> matches = matchService.getAllMatches();
        return ResponseEntity.status(200).body(matches);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMatch(@Valid @RequestBody Match match) {
        matchService.addMatch(match);
        return ResponseEntity.status(200).body(new ApiResponse("Match recorded successfully and ratings updated"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMatch(@PathVariable Integer id,
                                         @Valid @RequestBody Match match) {
        matchService.updateMatch(id, match);
        return ResponseEntity.status(200).body(new ApiResponse("Match updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMatch(@PathVariable Integer id) {
        matchService.deleteMatch(id);
        return ResponseEntity.status(200).body(new ApiResponse("Match deleted successfully"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getMatchById(@PathVariable Integer id) {
        Match match = matchService.getMatchById(id);
        return ResponseEntity.status(200).body(match);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getMatchesForUser(@PathVariable Integer userId) {
        List<Match> matches = matchService.getMatchesForUser(userId);
        return ResponseEntity.status(200).body(matches);
    }

    @PostMapping("/analyze/{userId}")
    public ResponseEntity<?> analyzeMatches(@PathVariable Integer userId) {
        matchService.analyzeUserAndEmail(userId);
        return ResponseEntity.status(200).body(new ApiResponse("sent to email successfully"));
    }
}