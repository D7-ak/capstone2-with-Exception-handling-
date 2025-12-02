package com.example.chessclubsystem.Controllers;


import com.example.chessclubsystem.Api.ApiResponse;
import com.example.chessclubsystem.Models.TournamentEntry;
import com.example.chessclubsystem.Services.TournamentEntryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/entry")
public class TournamentEntryController {

    private final TournamentEntryService entryService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllEntries() {
        List<TournamentEntry> entries = entryService.getAllEntries();
        return ResponseEntity.status(200).body(entries);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEntry(@Valid @RequestBody TournamentEntry entry) {
        entryService.addEntry(entry);
        return ResponseEntity.status(200).body(new ApiResponse("Player registered into tournament successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEntry(@PathVariable Integer id) {

        entryService.deleteEntry(id);
        return ResponseEntity.status(200).body(new ApiResponse("Tournament entry deleted successfully"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getEntryById(@PathVariable Integer id) {

        TournamentEntry entry = entryService.getEntryById(id);

        if (entry == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Entry not found"));
        }

        return ResponseEntity.status(200).body(entry);
    }

    @GetMapping("/tournament/{tournamentId}")
    public ResponseEntity<?> getEntriesByTournament(@PathVariable Integer tournamentId) {
        List<TournamentEntry> entries = entryService.getEntriesByTournament(tournamentId);
        if (entries.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No players registered"));
        }
        return ResponseEntity.status(200).body(entries);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getEntriesByUser(@PathVariable Integer userId) {
        List<TournamentEntry> entries = entryService.getEntriesByUser(userId);
        if (entries.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("User not registered in any tournament"));
        }
        return ResponseEntity.status(200).body(entries);
    }
}
