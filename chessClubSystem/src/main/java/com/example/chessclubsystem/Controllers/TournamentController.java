package com.example.chessclubsystem.Controllers;

import com.example.chessclubsystem.Api.ApiResponse;
import com.example.chessclubsystem.Models.Tournament;
import com.example.chessclubsystem.Services.TournamentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tournament")
public class TournamentController {

    private final TournamentService tournamentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTournaments() {
        List<Tournament> tournaments = tournamentService.getAllTournaments();
        return ResponseEntity.status(200).body(tournaments);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTournament(@Valid @RequestBody Tournament tournament, Errors errors) {

        if (errors.hasErrors()) {
            String msg = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(msg));
        }

        tournamentService.addTournament(tournament);
        return ResponseEntity.status(200).body(new ApiResponse("Tournament created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTournament(@PathVariable Integer id,@Valid @RequestBody Tournament tournament,Errors errors) {
        tournamentService.updateTournament(id, tournament);
        return ResponseEntity.status(200).body(new ApiResponse("Tournament updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTournament(@PathVariable Integer id) {

        tournamentService.deleteTournament(id);
        return ResponseEntity.status(200).body(new ApiResponse("Tournament deleted successfully"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getTournamentById(@PathVariable Integer id) {
        Tournament tournament = tournamentService.getTournamentById(id);
        if (tournament == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Tournament not found"));
        }
        return ResponseEntity.status(200).body(tournament);
    }
}